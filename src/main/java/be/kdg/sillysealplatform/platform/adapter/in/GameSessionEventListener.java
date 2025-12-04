package be.kdg.sillysealplatform.platform.adapter.in;

import be.kdg.sillysealplatform.common.events.platform.GameStartedEvent;
import be.kdg.sillysealplatform.platform.domain.value.LobbyId;
import be.kdg.sillysealplatform.platform.port.in.GameEventProjector;
import be.kdg.sillysealplatform.platform.port.in.command.ProjectGameStartedCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GameSessionEventListener {
    private final GameEventProjector projector;

    @EventListener
    public void on(GameStartedEvent event) {
        projector.project(new ProjectGameStartedCommand(
                event.sessionId(), LobbyId.of(event.lobbyId())
        ));
    }
}
