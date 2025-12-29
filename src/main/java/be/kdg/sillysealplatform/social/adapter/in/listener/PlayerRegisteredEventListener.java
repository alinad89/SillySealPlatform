package be.kdg.sillysealplatform.social.adapter.in.listener;

import be.kdg.sillysealplatform.common.events.platform.PlayerRegisteredEvent;
import be.kdg.sillysealplatform.social.port.in.dto.command.ProjectPlayerProjectionCommand;
import be.kdg.sillysealplatform.social.port.in.projector.PlayerProjectionProjector;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PlayerRegisteredEventListener {

    private final PlayerProjectionProjector playerProjectionProjector;

    @EventListener
    public void on(PlayerRegisteredEvent event) {
        var command = new ProjectPlayerProjectionCommand(
                event.playerId(),
                event.sub(),
                event.username(),
                event.email()
        );

        playerProjectionProjector.project(command);
    }
}
