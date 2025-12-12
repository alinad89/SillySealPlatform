package be.kdg.sillysealplatform.platform.adapter.in.listener;

import be.kdg.sillysealplatform.common.events.platform.AchievementUnlockedEvent;
import be.kdg.sillysealplatform.config.RabbitMQSetup;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class AchievementUnlockedListener {

    @RabbitListener(queues = RabbitMQSetup.ACHIEVEMENT_UNLOCKED_QUEUE)
    public void achievementUnlocked(AchievementUnlockedEvent event) {

    }
}
