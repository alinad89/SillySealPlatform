package be.kdg.sillysealplatform.platform.adapter.out.entity.mappers;

import be.kdg.sillysealplatform.platform.adapter.out.entity.GameProjectionJpaEntity;
import be.kdg.sillysealplatform.platform.domain.value.Achievement;
import be.kdg.sillysealplatform.platform.domain.value.Game;

import java.util.ArrayList;

public final class GameProjectionJpaMapper {

    private GameProjectionJpaMapper() {
    }

    public static Game fromJpa(GameProjectionJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        var achievements = entity.getAchievements().stream()
                .map(ach -> new Achievement(
                        ach.getId(),
                        ach.getName(),
                        ach.getIconUrl(),
                        ach.getInstructions()
                ))
                .toList();

        return new Game(
                entity.getId(),
                entity.getKey(),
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
                entity.getDeveloperName()
        );
    }

    public static GameProjectionJpaEntity toJpa(Game game) {
        if (game == null) {
            return null;
        }

        var achievementEmbeddables = game.achievements() != null
                ? game.achievements().stream()
                    .map(ach -> new GameProjectionJpaEntity.ProjectionAchievementEmbeddable(
                            ach.id(),
                            ach.name(),
                            ach.iconUrl(),
                            ach.instructions()
                    ))
                    .toList()
                : new ArrayList<GameProjectionJpaEntity.ProjectionAchievementEmbeddable>();

        return new GameProjectionJpaEntity(
                game.id(),
                game.key(),
                game.name(),
                game.description(),
                game.rules(),
                game.shortDescription(),
                game.version(),
                game.tags() != null ? new ArrayList<>(game.tags()) : new ArrayList<>(),
                game.url(),
                game.thumbnailUrl(),
                game.coverImageUrl(),
                game.developerName(),
                achievementEmbeddables
        );
    }
}
