package be.kdg.sillysealplatform.platform.domain.lobby;

import be.kdg.sillysealplatform.common.events.DomainEvent;
import be.kdg.sillysealplatform.common.events.platform.LobbyOfOnePlayerIsReadyToPlayPveEvent;
import be.kdg.sillysealplatform.common.events.platform.LobbyOfTwoPlayersIsReadyToPlayPvPEvent;
import be.kdg.sillysealplatform.platform.domain.enums.AiType;
import be.kdg.sillysealplatform.platform.domain.exceptions.InvalidLobbyPlayerAmountForTwoPlayerGameException;
import be.kdg.sillysealplatform.platform.domain.exceptions.PlayerIsNotInLobbyException;

import java.util.function.Consumer;

public class SelfHostedGameStartStrategy implements GameStartStrategy {
    @Override
    public void lobbyIsReady(LobbyMembership membership, Consumer<DomainEvent> eventRegister) {
        this.startingGameChecks(membership);
        membership.getLobby().startGame();

        if (membership.getLobby().getAiType() != AiType.NONE) {
            // PvE game - determine aiDifficulty based on aiType
            String aiDifficulty = switch (membership.getLobby().getAiType()) {
                case MCTS -> membership.getLobby().getAiDifficulty().name();
                case ML -> "ML";
                default -> throw new IllegalStateException("Invalid AI type for PvE: " + membership.getLobby().getAiType());
            };

            eventRegister.accept(new LobbyOfOnePlayerIsReadyToPlayPveEvent(
                    membership.getMember().getSub(),
                    membership.getMember().getId().id(),
                    aiDifficulty
            ));
        } else {
            // PvP game
            eventRegister.accept(new LobbyOfTwoPlayersIsReadyToPlayPvPEvent(
                    membership.getLobby().getId().id(),
                    membership.getMember().getSub(),
                    membership.getOtherParticipants().getFirst().getSub()
            ));
        }
    }

    private void startingGameChecks(LobbyMembership membership) {
        if (membership.getLobby() == null) {
            throw new PlayerIsNotInLobbyException("This player is not in a lobby");
        }

        boolean isPvE = membership.getLobby().getAiType() != AiType.NONE;

        if (membership.getOtherParticipants().size() != 1 && !isPvE) {
            throw new InvalidLobbyPlayerAmountForTwoPlayerGameException("There are not enough or more than one player in a lobby");
        }
        if (isPvE && !membership.getOtherParticipants().isEmpty()) {
            throw new InvalidLobbyPlayerAmountForTwoPlayerGameException("To play with ai, lobby must be empty");
        }
    }
}
