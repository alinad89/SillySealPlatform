package be.kdg.sillysealplatform.platform.domain;

import be.kdg.sillysealplatform.common.events.DomainEvent;
import be.kdg.sillysealplatform.common.events.platform.LobbyOfOnePlayerIsReadyToPlayPveEvent;
import be.kdg.sillysealplatform.common.events.platform.LobbyOfTwoPlayersIsReadyToPlayPvPEvent;
import be.kdg.sillysealplatform.platform.domain.exceptions.InvalidLobbyPlayerAmountForTwoPlayerGameException;
import be.kdg.sillysealplatform.platform.domain.exceptions.PlayerAlreadyInLobbyException;
import be.kdg.sillysealplatform.platform.domain.exceptions.PlayerIsNotInLobbyException;
import be.kdg.sillysealplatform.platform.domain.value.Game;
import be.kdg.sillysealplatform.platform.domain.value.LobbyMembershipId;
import be.kdg.sillysealplatform.platform.domain.value.PlayerId;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class LobbyMembership {
    private LobbyMembershipId id;
    private Lobby lobby;
    private Player member;
    private List<Player> otherParticipants;
    private String link;

    private List<DomainEvent> events = new ArrayList<>();

    private LobbyMembership(Player member) {
        this(LobbyMembershipId.random(), null, member, new ArrayList<>(), "");
    }

    private LobbyMembership(LobbyMembershipId id, Lobby lobby, Player member, List<Player> otherParticipants, String link) {
        this.id = id;
        this.lobby = lobby;
        this.member = member;
        this.otherParticipants = otherParticipants;
        this.link = link;
    }

    public static LobbyMembership create(Player member) {
        return new LobbyMembership(member);
    }

    public static LobbyMembership rehydrate(LobbyMembershipId id, Player member, List<Player> otherParticipants, Lobby lobby, String link) {
        return new LobbyMembership(id, lobby, member, otherParticipants, link);
    }

    public void createLobby(Game game) {
        if (lobby != null) {
            throw new PlayerAlreadyInLobbyException("This player already has a lobby");
        }
        this.lobby = Lobby.create(game);
    }

    public void startGame() {
        this.startingGameChecks();
        this.lobby.startGame();
        if (this.lobby.isWithAi()) {
            this.registerEvent(new LobbyOfOnePlayerIsReadyToPlayPveEvent(this.member.getSub(), this.lobby.getId().id()));
        } else {
            this.registerEvent(new LobbyOfTwoPlayersIsReadyToPlayPvPEvent(
                    this.lobby.getId().id(),
                    this.member.getSub(),
                    this.otherParticipants.getFirst().getSub()
            ));
        }
    }

    private void startingGameChecks() {
        if (this.lobby == null) {
            throw new PlayerIsNotInLobbyException("This player is not in a lobby");
        }
        if (otherParticipants.size() != 1 && !this.lobby.isWithAi()) {
            throw new InvalidLobbyPlayerAmountForTwoPlayerGameException("There are not enough or more than one player in a lobby");
        }
        if (this.lobby.isWithAi() && !otherParticipants.isEmpty()) {
            throw new InvalidLobbyPlayerAmountForTwoPlayerGameException("To play with ai, lobby must be empty");
        }
    }


    private void registerEvent(DomainEvent event) {
        this.events.add(event);
    }

    public List<DomainEvent> pullEvents() {
        List<DomainEvent> copy = List.copyOf(events);
        events.clear();
        return copy;
    }
}
