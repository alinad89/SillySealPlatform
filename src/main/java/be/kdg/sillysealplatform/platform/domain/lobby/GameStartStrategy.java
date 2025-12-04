package be.kdg.sillysealplatform.platform.domain.lobby;

import be.kdg.sillysealplatform.common.events.DomainEvent;

import java.util.function.Consumer;

public interface GameStartStrategy {
    void lobbyIsReady(LobbyMembership membership, Consumer<DomainEvent> eventRegister);
}
