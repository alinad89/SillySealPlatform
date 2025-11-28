package be.kdg.sillysealplatform.developer.adapters.out.entity.mappers;

import be.kdg.sillysealplatform.developer.adapters.out.entity.GameJpaEntity;
import be.kdg.sillysealplatform.developer.adapters.out.entity.embeddable.AchievementJpaEntity;
import be.kdg.sillysealplatform.developer.domain.Achievement;
import be.kdg.sillysealplatform.developer.domain.AchievementId;

public final class AchievementJpaMapper {

    private AchievementJpaMapper() {}

    /* ---------- JPA → Domain ---------- */
    public static Achievement fromJpa(AchievementJpaEntity entity) {
        if (entity == null) return null;

        return Achievement.rehydrate(
                new AchievementId(entity.getAchievementId()),
                entity.getName(),
                entity.getInstructions(),
                entity.getIconUrl()
        );
    }

    /* ---------- Domain → JPA ---------- */
    public static AchievementJpaEntity toJpa(Achievement achievement, GameJpaEntity gameEntity) {
        if (achievement == null) return null;

        return new AchievementJpaEntity(
                achievement.getId().id(),
                gameEntity,
                achievement.getName(),
                achievement.getInstructions(),
                achievement.getIconUrl()
        );
    }
}
