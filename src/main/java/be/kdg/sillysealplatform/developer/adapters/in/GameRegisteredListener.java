package be.kdg.sillysealplatform.developer.adapters.in;

import be.kdg.sillysealplatform.common.events.ChessGameRegisteredEvent;
import be.kdg.sillysealplatform.developer.ports.in.GameRegisteredProjector;
import be.kdg.sillysealplatform.developer.ports.in.command.RegisteredGameCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Component("gameRegisteredListenerDeveloperBC")
@RequiredArgsConstructor
public class GameRegisteredListener {

    private final GameRegisteredProjector projector;

    @EventListener
    public void on(ChessGameRegisteredEvent event) {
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
