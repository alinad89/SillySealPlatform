package be.kdg.sillysealplatform.chessanticorruption.core;

import be.kdg.sillysealplatform.chessanticorruption.domain.messages.GameRegisteredMessage;
import be.kdg.sillysealplatform.chessanticorruption.domain.policy.GameRegisteredPolicy;
import be.kdg.sillysealplatform.common.events.developer.ExternalGameSubmittedEvent;
import be.kdg.sillysealplatform.chessanticorruption.port.in.GameRegisteredIngestionPort;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GameRegisteredProcessor implements GameRegisteredIngestionPort {

    private final GameRegisteredPolicy policy;
    private final ApplicationEventPublisher eventPublisher;

    public void process(GameRegisteredMessage message) {
        ExternalGameSubmittedEvent event = policy.translate(message);
        eventPublisher.publishEvent(event);
    }
}
