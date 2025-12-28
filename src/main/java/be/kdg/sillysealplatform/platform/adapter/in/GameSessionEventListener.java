package be.kdg.sillysealplatform.platform.adapter.in;

import be.kdg.sillysealplatform.common.events.platform.GameEndedEvent;
import be.kdg.sillysealplatform.common.events.platform.GameStartedEvent;
import be.kdg.sillysealplatform.platform.domain.enums.GameResult;
import be.kdg.sillysealplatform.platform.domain.value.LobbyId;
import be.kdg.sillysealplatform.platform.domain.value.PlayerId;
import be.kdg.sillysealplatform.platform.domain.value.SessionResult;
import be.kdg.sillysealplatform.platform.port.in.projector.GameEventProjector;
import be.kdg.sillysealplatform.platform.port.in.dto.command.ProjectGameEndedCommand;
import be.kdg.sillysealplatform.platform.port.in.dto.command.ProjectGameStartedCommand;
import be.kdg.sillysealplatform.config.RabbitMQSetup;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import static be.kdg.sillysealplatform.config.RabbitMQSetup.GAME_ENDED_QUEUE;
import static be.kdg.sillysealplatform.config.RabbitMQSetup.GAME_STARTED_QUEUE;

@Slf4j
@Component
@RequiredArgsConstructor
public class GameSessionEventListener {
    private final GameEventProjector projector;

    @RabbitListener(
       queues = {GAME_STARTED_QUEUE}
    )
    public void on(GameStartedEvent event) {
        projector.project(new ProjectGameStartedCommand(
                event.sessionId(), LobbyId.of(event.lobbyId())
        ));
    }

    @RabbitListener(
            queues = {GAME_ENDED_QUEUE}
    )
    public void on(GameEndedEvent event) {
        log.debug("GAME ENDED MESSAGE RECEIVED");
        projector.project(new ProjectGameEndedCommand(
                event.sessionId(), LobbyId.of(event.lobbyId()), event.results()
                .stream()
                .map(r -> new SessionResult(r.playerId(), GameResult.valueOf(r.result().toString())))
                .toList()
        ));
        log.debug("GAME ENDED MESSAGE PROCESSED");
    }
}
