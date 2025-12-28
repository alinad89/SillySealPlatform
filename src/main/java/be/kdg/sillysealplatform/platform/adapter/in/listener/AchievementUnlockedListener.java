package be.kdg.sillysealplatform.platform.adapter.in.listener;

import be.kdg.sillysealplatform.common.events.platform.AchievementUnlockedEvent;
import be.kdg.sillysealplatform.config.RabbitMQSetup;
import be.kdg.sillysealplatform.platform.domain.value.GameId;
import be.kdg.sillysealplatform.platform.port.in.projector.AchievementUnlockedProjector;
import be.kdg.sillysealplatform.platform.port.in.dto.command.UnlockAchievementCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.UUID;

@RequiredArgsConstructor
@Component
public class AchievementUnlockedListener {

    private final AchievementUnlockedProjector achievementUnlockedProjector;

    @RabbitListener(queues = RabbitMQSetup.ACHIEVEMENT_UNLOCKED_QUEUE)
    public void on(AchievementUnlockedEvent event) {
        achievementUnlockedProjector.project(new UnlockAchievementCommand(event.achievementName(),event.subjectId(),
                GameId.of(UUID.fromString(event.developerApiKey()))));
    }
}
