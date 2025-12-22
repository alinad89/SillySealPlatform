package be.kdg.sillysealplatform.platform.adapter.out.ws;

import be.kdg.sillysealplatform.common.events.DomainEventWithCatalog;
import be.kdg.sillysealplatform.common.events.EventCatalog;
import be.kdg.sillysealplatform.common.events.platform.ExternalGameSessionCreatedEvent;
import be.kdg.sillysealplatform.common.events.platform.GameSessionCreatedEvent;
import be.kdg.sillysealplatform.common.events.platform.GameSessionFinishedEvent;
import be.kdg.sillysealplatform.platform.domain.lobby.LobbyMembership;
import be.kdg.sillysealplatform.platform.port.out.SaveLobbyMembershipPort;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Order(0)
@Component
@RequiredArgsConstructor
public class SessionLinkWebSocketAdapter implements SaveLobbyMembershipPort {

    private final SimpMessagingTemplate messagingTemplate;

    private void sendSessionLink(GameSessionCreatedEvent event) {
        var link = event.sessionLink();

        var destination = "/topic/game-sessions/%s".formatted(event.lobbyId().toString());
        messagingTemplate.convertAndSend(destination, link);
    }

    private void sendExternalSessionLink(ExternalGameSessionCreatedEvent event) {
        var payload = new ExternalSessionPayload(event.gameUrl(),event.playerIdpId1(),event.playerIdpId2());
        var destination = "/topic/game-sessions/%s".formatted(event.lobbyId().toString());
        messagingTemplate.convertAndSend(destination, payload);

    }

    private void sendFinishSessionSignal(GameSessionFinishedEvent event) {
        var destination = "/topic/game-sessions/%s/finished".formatted(event.lobbyId().toString());
        messagingTemplate.convertAndSend(destination, event.lobbyId());
    }

    @Override
    public LobbyMembership save(LobbyMembership lobbyMembership) {

        List<DomainEventWithCatalog> events = lobbyMembership.pullEvents().stream()
                .filter(DomainEventWithCatalog.class::isInstance)
                .map(DomainEventWithCatalog.class::cast).toList();


        events.stream().filter(e -> e.eventCatalog()== EventCatalog.GAMEFLOW_GAME_STARTED)
                .map(GameSessionCreatedEvent.class::cast)
                .forEach(this::sendSessionLink);

        events.stream().filter(e -> e.eventCatalog()== EventCatalog.GAMEFLOW_EXTERNAL_GAME_STARTED)
                .map(ExternalGameSessionCreatedEvent.class::cast)
                .forEach(this::sendExternalSessionLink);

        events.stream().filter(e -> e.eventCatalog()== EventCatalog.GAMEFLOW_GAME_FINISHED)
                .map(GameSessionFinishedEvent.class::cast)
                .forEach(this::sendFinishSessionSignal);
        return lobbyMembership;
    }

    record ExternalSessionPayload(
            String url,
            String playerId1,
            String playerId2
    ) {

    }
}
