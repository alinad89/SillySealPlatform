package be.kdg.sillysealplatform.platform.adapter.in;

import be.kdg.sillysealplatform.common.events.platform.GamePublishedEvent;
import be.kdg.sillysealplatform.platform.domain.enums.GameTags;
import be.kdg.sillysealplatform.platform.domain.value.Achievement;
import be.kdg.sillysealplatform.platform.domain.value.AchievementId;
import be.kdg.sillysealplatform.platform.domain.value.GameId;
import be.kdg.sillysealplatform.platform.domain.value.GamePrice;
import be.kdg.sillysealplatform.platform.port.in.projector.GamePublishedProjector;
import be.kdg.sillysealplatform.platform.port.in.dto.command.RegisterGameCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GamePublishedEventListener {
    private final GamePublishedProjector projector;

    @EventListener
    public void on(GamePublishedEvent event) {
        projector.project(new RegisterGameCommand(
                GameId.of(event.id()),
                event.name(),
                event.description(),
                event.thumbnail(),
                event.coverImageUrl(),
                event.rules(),
                event.shortDescription(),
                event.tags().stream().map(GameTags::valueOf).toList(),
                event.version(),
                event.achievements().stream().map(a -> new Achievement(AchievementId.of(a.id()),
                        a.name(),a.iconUrl(),a.instructions())).toList(),
                event.url(),
                event.external(),
                new GamePrice(event.price().amount())
        ));
    }
}
