package be.kdg.sillysealplatform.platform.domain;

import be.kdg.sillysealplatform.common.events.DomainEvent;
import be.kdg.sillysealplatform.common.events.platform.PlayerRegisteredEvent;
import be.kdg.sillysealplatform.platform.domain.lobby.LobbyMembership;
import be.kdg.sillysealplatform.platform.domain.value.GameLibraryId;
import be.kdg.sillysealplatform.platform.domain.value.PlayerId;
import be.kdg.sillysealplatform.platform.domain.value.PlayerWithSupportingEntities;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
public class Player {
    private PlayerId id;
    private String username;
    private String email;
    private GameLibraryId gameLibrary;
    private UUID history;
    private String sub;

    private final List<DomainEvent> events = new ArrayList<>();


    private Player(PlayerId id, String username, String email, GameLibraryId gameLibrary, UUID history, String sub) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.gameLibrary = gameLibrary;
        this.history = history;
        this.sub = sub;
    }

    private Player(String username, String email, String sub, GameLibraryId gameLibrary) {
        this(PlayerId.random(), username, email, gameLibrary, UUID.randomUUID(), sub);
    }

    public static PlayerWithSupportingEntities create(String username, String email, String sub) {
        var gameLibrary = GameLibrary.create();
        var player = new Player(username, email, sub,gameLibrary.getId());
        player.registerEvent(new PlayerRegisteredEvent(
                player.getId().id(),
                player.getSub(),
                player.getUsername(),
                player.getEmail()
        ));
        LobbyMembership lobbyMembership = LobbyMembership.create(player);
        return new PlayerWithSupportingEntities(player, gameLibrary, lobbyMembership);
    }

    public static Player rehydrate(PlayerId id, String username, String email, GameLibraryId gameLibrary, UUID history, String sub) {
        return new Player(id, username, email, gameLibrary, history, sub);
    }

    private void registerEvent(DomainEvent event) {
        events.add(event);
    }

    public List<DomainEvent> pullEvents() {
        List<DomainEvent> copy = List.copyOf(events);
        events.clear();
        return copy;
    }
}
