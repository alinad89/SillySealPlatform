package be.kdg.sillysealplatform.social.adapters.in.listener;

import be.kdg.sillysealplatform.common.events.platform.PlayerRegisteredEvent;
import be.kdg.sillysealplatform.social.ports.in.PlayerProjectionProjector;
import be.kdg.sillysealplatform.social.ports.in.command.ProjectPlayerProjectionCommand;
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
