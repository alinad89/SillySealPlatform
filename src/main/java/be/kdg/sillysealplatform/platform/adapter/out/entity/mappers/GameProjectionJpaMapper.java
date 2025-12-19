package be.kdg.sillysealplatform.platform.adapter.out.entity.mappers;

import be.kdg.sillysealplatform.platform.adapter.out.entity.GameProjectionJpaEntity;
import be.kdg.sillysealplatform.platform.domain.value.Achievement;
import be.kdg.sillysealplatform.platform.domain.value.AchievementId;
import be.kdg.sillysealplatform.platform.domain.value.Game;
import be.kdg.sillysealplatform.platform.domain.value.GameId;
import be.kdg.sillysealplatform.platform.domain.value.GamePrice;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;

public final class GameProjectionJpaMapper {

    private GameProjectionJpaMapper() {
    }

    public static Game fromJpa(GameProjectionJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        var achievements = entity.getAchievements().stream()
                .map(ach -> new Achievement(
                        new AchievementId(ach.getId()),
                        ach.getName(),
                        ach.getIconUrl(),
                        ach.getInstructions()
                ))
                .toList();

        return Game.project(
                new GameId(entity.getId()),
                entity.getName(),
                entity.getDescription(),
                entity.getThumbnailUrl(),
                entity.getCoverImageUrl(),
                entity.getRules(),
                entity.getShortDescription(),
                entity.getVersion(),
                new ArrayList<>(entity.getTags()),
                new ArrayList<>(achievements),
                entity.getUrl(),
                entity.isExternal(),
                entity.getPrice() != null ? new GamePrice(entity.getPrice()) : new GamePrice(BigDecimal.ZERO)
        );
    }

    public static GameProjectionJpaEntity toJpa(Game game) {
        if (game == null) {
            return null;
        }

        var key = game.id() != null && game.id().id() != null
                ? game.id().id().toString()
                : null;

        var achievementEmbeddables = game.achievements() != null
                ? game.achievements().stream()
                    .map(ach -> new GameProjectionJpaEntity.ProjectionAchievementEmbeddable(
                            ach.id().id(),
                            ach.name(),
                            ach.iconUrl(),
                            ach.instructions()
                    ))
                    .toList()
                : new ArrayList<GameProjectionJpaEntity.ProjectionAchievementEmbeddable>();

        return new GameProjectionJpaEntity(
                game.id() != null ? game.id().id() : null,
                key,
                game.name(),
                game.description(),
                game.rules(),
                game.shortDescription(),
                game.version(),
                game.price() != null ? game.price().amount() : BigDecimal.ZERO,
                game.tags() != null ? new HashSet<>(game.tags()) : new HashSet<>(),
                game.url(),
                game.thumbnailUrl(),
                game.coverImageUrl(),
                game.external(),
                new HashSet<>(achievementEmbeddables)
        );
    }
}
