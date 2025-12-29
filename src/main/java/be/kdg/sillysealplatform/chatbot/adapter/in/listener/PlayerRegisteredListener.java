package be.kdg.sillysealplatform.chatbot.adapter.in.listener;

import be.kdg.sillysealplatform.chatbot.domain.value.id.UserId;
import be.kdg.sillysealplatform.chatbot.domain.value.id.ExternalUserReference;
import be.kdg.sillysealplatform.chatbot.port.in.projector.PlayerRegisteredProjector;
import be.kdg.sillysealplatform.chatbot.port.in.dto.command.ProjectPlayerRegisteredCommand;
import be.kdg.sillysealplatform.common.events.platform.PlayerRegisteredEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PlayerRegisteredListener {
    private final PlayerRegisteredProjector playerRegisteredProjector;

    @EventListener
    public void on(PlayerRegisteredEvent event){
        var command = new ProjectPlayerRegisteredCommand(
                UserId.of(event.playerId()),
                ExternalUserReference.of(event.sub()),
                event.username()
        );
        playerRegisteredProjector.project(command);
    }

}
