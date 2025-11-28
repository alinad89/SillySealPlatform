package be.kdg.sillysealplatform.developer.adapters.out.entity.mappers;

import be.kdg.sillysealplatform.developer.adapters.out.entity.GameJpaEntity;
import be.kdg.sillysealplatform.developer.adapters.out.entity.embeddable.AchievementEmbeddable;
import be.kdg.sillysealplatform.developer.domain.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.domain.GameId;

import java.util.ArrayList;
import java.util.List;

public final class GameJpaMapper {

    private GameJpaMapper() {
    }

    /* ---------- JPA → Domain ---------- */
    public static Game fromJpa(GameJpaEntity entity) {
        if (entity == null) return null;

        var achievements = entity.getAchievements().stream()
                .map(AchievementJpaMapper::fromJpa)
                .toList();

        return Game.rehydrate(
                new GameId(entity.getId()),
                entity.getDeveloperId() != null ? new DeveloperId(entity.getDeveloperId()) : null,
                entity.getName(),
                entity.getDescription(),
                entity.getShortDescription(),
                entity.getRules(),
                entity.getVersion(),
                entity.getTags(),
                entity.getUrl(),
                entity.getThumbnailUrl(),
                entity.getCoverImageUrl(),
                entity.getBackendBundleUrl(),
                entity.getStatus(),
                entity.getCreatedAt(),
                entity.getUpdatedAt(),
                new ArrayList<>(achievements)
        );
    }


    /* ---------- Domain → JPA ---------- */
    public static GameJpaEntity toJpa(Game game) {
        if (game == null) return null;

        var gameId = game.getId() != null ? game.getId().id() : null;
        var developerId = game.getDeveloperId() != null ? game.getDeveloperId().id() : null;

        var achievementEmbeddables =
                game.getAchievements() == null
                        ? List.<AchievementEmbeddable>of()
                        : game.getAchievements().stream()
                        .map(AchievementJpaMapper::toJpa)
                        .toList();

        return new GameJpaEntity(
                gameId,
                developerId,
                game.getName(),
                game.getDescription(),
                game.getRules(),
                game.getShortDescription(),
                game.getVersion(),
                new ArrayList<>(game.getTags()),
                game.getUrl(),
                achievementEmbeddables,
                game.getThumbnailUrl(),
                game.getCoverImageUrl(),
                game.getStatus(),
                game.getUpdatedAt(),
                game.getCreatedAt(),
                game.getBackendBundleUrl()


                   // ← Correct place for achievements
        );
    }
}
