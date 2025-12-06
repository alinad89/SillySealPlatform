package be.kdg.sillysealplatform.platform.domain.lobby;

import be.kdg.sillysealplatform.common.events.DomainEvent;
import be.kdg.sillysealplatform.platform.domain.Player;
import be.kdg.sillysealplatform.platform.domain.exceptions.PlayerAlreadyInLobbyException;
import be.kdg.sillysealplatform.platform.domain.exceptions.SessionIsNotReadyException;
import be.kdg.sillysealplatform.platform.domain.value.Game;
import be.kdg.sillysealplatform.platform.domain.value.LobbyMembershipId;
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
    private String sessionId;

    private List<DomainEvent> events = new ArrayList<>();
    private static final String GAME_GATEWAY_DEFAULT_PATH =
            "http://localhost:8081/games/";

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

    public void joinLobby(Lobby existingLobby, Player otherPlayer) {
        if (this.lobby != null) {
            throw new PlayerAlreadyInLobbyException("This player already has a lobby");
        }
        this.lobby = existingLobby;
        this.otherParticipants = List.of(otherPlayer);
    }

    public void startGame() {
        var strategy = this.lobby.getGame().external() ? GameStartStrategyFactory.external() :
                GameStartStrategyFactory.selfHosted();
        strategy.lobbyIsReady(this,this::registerEvent);
    }

    public void createSession(String sessionId) {
        this.lobby.markAsInGame();
        this.link = GAME_GATEWAY_DEFAULT_PATH +
                this.lobby.getGame().id().id().toString() + "/sessions/" + sessionId;
    }

    public String getSession() {
        if (this.link.isEmpty()) {
            throw new SessionIsNotReadyException("Session is not ready");
        }
        return this.link;
    }

    public void finishSession() {
        //TODO: Add to game history
        this.lobby = null;
        this.link = null;
        this.otherParticipants = new ArrayList<>();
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
