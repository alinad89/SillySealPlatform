package be.kdg.sillysealplatform.developer.adapters.out.entity.mappers;

import be.kdg.sillysealplatform.developer.adapters.out.entity.embeddable.AchievementEmbeddable;
import be.kdg.sillysealplatform.developer.domain.Achievement;
import be.kdg.sillysealplatform.developer.domain.AchievementId;

import java.util.UUID;

public final class AchievementJpaMapper {

    private AchievementJpaMapper() {}

    public static Achievement fromJpa(AchievementEmbeddable emb) {
        return Achievement.rehydrate(
                new AchievementId(UUID.fromString(emb.getAchievementId())),
                emb.getName(),
                emb.getInstructions(),
                emb.getIconUrl()
        );
    }

    public static AchievementEmbeddable toJpa(Achievement achievement) {
        return new AchievementEmbeddable(
                achievement.id().id().toString(),
                achievement.name(),
                achievement.instructions(),
                achievement.iconUrl()
        );
    }
}


