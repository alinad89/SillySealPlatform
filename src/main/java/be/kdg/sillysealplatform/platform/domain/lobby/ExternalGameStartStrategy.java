package be.kdg.sillysealplatform.platform.domain.lobby;

import be.kdg.sillysealplatform.common.events.DomainEvent;
import be.kdg.sillysealplatform.common.events.platform.ExternalGameSessionCreatedEvent;
import be.kdg.sillysealplatform.common.events.platform.LobbyIsReadyForExternalGameEvent;
import be.kdg.sillysealplatform.platform.domain.Player;
import be.kdg.sillysealplatform.platform.domain.exceptions.InvalidLobbyPlayerAmountForTwoPlayerGameException;
import be.kdg.sillysealplatform.platform.domain.exceptions.PlayerIsNotInLobbyException;
import be.kdg.sillysealplatform.platform.domain.value.PlayerId;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;

public class ExternalGameStartStrategy implements GameStartStrategy {

    @Override
    public void lobbyIsReady(LobbyMembership membership, Consumer<DomainEvent> eventRegister) {
        this.startingGameChecks(membership);
        membership.getLobby().startGame();

        List<UUID> players = new ArrayList<>();
        players.add(membership.getMember().getId().id());
        players.addAll(membership.getOtherParticipants().stream()
                .map(Player::getId)
                .map(PlayerId::id)
                .toList());

        eventRegister.accept(new LobbyIsReadyForExternalGameEvent(
                membership.getLobby().getId().id(),
                players
        ));
        eventRegister.accept(new ExternalGameSessionCreatedEvent(
                players.getFirst().toString(), players.getLast().toString(), membership.getLobby().getGame().url(),
                membership.getLobby().getId().id()
        ));
    }

    private void startingGameChecks(LobbyMembership membership) {
        if (membership.getLobby() == null) {
            throw new PlayerIsNotInLobbyException("This player is not in a lobby");
        }

        boolean isPvE = membership.getLobby().getAiType() != be.kdg.sillysealplatform.platform.domain.enums.AiType.NONE;

        if (membership.getOtherParticipants().size() != 1 && !isPvE) {
            throw new InvalidLobbyPlayerAmountForTwoPlayerGameException("There are not enough or more than one player in a lobby");
        }
    }
}
