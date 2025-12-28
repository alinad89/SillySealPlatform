package be.kdg.sillysealplatform.platform.domain;

import be.kdg.sillysealplatform.common.events.DomainEvent;
import be.kdg.sillysealplatform.common.events.platform.PlayerRegisteredEvent;
import be.kdg.sillysealplatform.platform.domain.lobby.LobbyMembership;
import be.kdg.sillysealplatform.platform.domain.value.ExternalPlayerReference;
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
    private ExternalPlayerReference externalReference;

    private final List<DomainEvent> events = new ArrayList<>();


    private Player(PlayerId id, String username, String email, GameLibraryId gameLibrary, UUID history, ExternalPlayerReference externalReference) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.gameLibrary = gameLibrary;
        this.history = history;
        this.externalReference = externalReference;
    }

    private Player(String username, String email, ExternalPlayerReference externalReference, GameLibraryId gameLibrary) {
        this(PlayerId.generate(), username, email, gameLibrary, UUID.randomUUID(), externalReference);
    }

    public static PlayerWithSupportingEntities create(String username, String email, ExternalPlayerReference externalReference) {
        var gameLibrary = GameLibrary.create();
        var player = new Player(username, email, externalReference, gameLibrary.getId());
        player.registerEvent(new PlayerRegisteredEvent(
                player.getId().id(),
                player.getExternalReference().value(),
                player.getUsername(),
                player.getEmail()
        ));
        LobbyMembership lobbyMembership = LobbyMembership.create(player);
        return new PlayerWithSupportingEntities(player, gameLibrary, lobbyMembership);
    }

    public static Player rehydrate(PlayerId id, String username, String email, GameLibraryId gameLibrary, UUID history, ExternalPlayerReference externalReference) {
        return new Player(id, username, email, gameLibrary, history, externalReference);
    }

    public String getSub() {
        return externalReference.value();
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
