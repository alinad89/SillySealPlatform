package be.kdg.sillysealplatform.developer.adapter.in;

import be.kdg.sillysealplatform.common.events.developer.ExternalGameSubmittedEvent;
import be.kdg.sillysealplatform.developer.port.in.dto.command.RegisteredGameCommand;
import be.kdg.sillysealplatform.developer.port.in.projector.GameRegisteredProjector;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Component("gameRegisteredListenerDeveloperBC")
@RequiredArgsConstructor
public class GameRegisteredListener {

    private final GameRegisteredProjector projector;

    @EventListener
    public void on(ExternalGameSubmittedEvent event) {

        List<RegisteredGameCommand.AchievementData> achievements =
                event.availableAchievements().stream()
                        .map(a -> new RegisteredGameCommand.AchievementData(
                                a.code(),
                                a.description(),
                                a.iconUrl()
                        ))
                        .toList();

        var command = new RegisteredGameCommand(
                event.registrationId(),
                event.name(),
                event.description(),
                event.rules(),
                event.version(),
                event.tags(),
                event.frontendUrl(),
                event.thumbnailUrl(),
                event.coverImageUrl(),
                achievements
        );

        projector.project(command);
    }
}
