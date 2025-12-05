package be.kdg.sillysealplatform.platform.adapter.in;

import be.kdg.sillysealplatform.common.events.platform.GameEndedEvent;
import be.kdg.sillysealplatform.common.events.platform.GameStartedEvent;
import be.kdg.sillysealplatform.platform.domain.value.LobbyId;
import be.kdg.sillysealplatform.platform.port.in.GameEventProjector;
import be.kdg.sillysealplatform.platform.port.in.command.ProjectGameEndedCommand;
import be.kdg.sillysealplatform.platform.port.in.command.ProjectGameStartedCommand;
import be.kdg.sillysealplatform.config.RabbitMQSetup;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GameSessionEventListener {
    private final GameEventProjector projector;

    @RabbitListener(queues = RabbitMQSetup.GAME_STARTED_QUEUE)
    public void on(GameStartedEvent event) {
        projector.project(new ProjectGameStartedCommand(
                event.sessionId(), LobbyId.of(event.lobbyId())
        ));
    }

    @RabbitListener(queues = RabbitMQSetup.GAME_ENDED_QUEUE)
    public void on(GameEndedEvent event) {
        projector.project(new ProjectGameEndedCommand(
                event.sessionId(), LobbyId.of(event.lobbyId())
        ));
    }
}
