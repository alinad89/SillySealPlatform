package be.kdg.sillysealplatform.chessanticorruption.adapter.out;

import be.kdg.sillysealplatform.chessanticorruption.domain.LobbyProjection;
import be.kdg.sillysealplatform.chessanticorruption.port.out.SaveLobbyProjectionPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Order(2)
@Component
@RequiredArgsConstructor
@Slf4j
public class LobbyProjectionEventPublisher implements SaveLobbyProjectionPort {

    private final ApplicationEventPublisher eventPublisher;

    @Override
    public void save(LobbyProjection lobbyProjection) {
        lobbyProjection.getDomainEvents().forEach(event -> {
            log.info("Publishing domain event: {}", event.getClass().getSimpleName());
            eventPublisher.publishEvent(event);
        });
        lobbyProjection.clearDomainEvents();
    }

    @Override
    public void deleteByLobbyId(UUID lobbyId) {
        // no events for deletion
    }
}
