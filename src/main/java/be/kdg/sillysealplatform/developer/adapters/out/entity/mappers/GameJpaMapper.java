package be.kdg.sillysealplatform.developer.adapters.out.entity.mappers;

import be.kdg.sillysealplatform.developer.adapters.out.entity.DeveloperJpaEntity;
import be.kdg.sillysealplatform.developer.adapters.out.entity.GameJpaEntity;
import be.kdg.sillysealplatform.developer.domain.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.domain.GameId;

import java.util.ArrayList;

public final class GameJpaMapper {

    private GameJpaMapper() {
    }

    public static Game fromJpa(GameJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        return Game.rehydrate(
                new GameId(entity.getId()),
                new DeveloperId(entity.getDeveloper().getId()),
                entity.getKey(),
                entity.getName(),
                entity.getDescription(),
                entity.getShortDescription(),
                entity.getRules(),
                entity.getVersion(),
                new ArrayList<>(entity.getTags()),
                entity.getUrl(),
                entity.getThumbnailUrl(),
                entity.getCoverImageUrl(),
                entity.getBackendBundleUrl(),
                entity.getFrontendBundleUrl(),
                entity.getStatus(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public static GameJpaEntity toJpa(Game game, DeveloperJpaEntity developerEntity) {
        if (game == null) {
            return null;
        }

        var gameId = game.getId() != null ? game.getId().id() : null;

        return new GameJpaEntity(
                gameId,
                game.getKey(),
                game.getName(),
                game.getDescription(),
                game.getRules(),
                game.getShortDescription(),
                game.getVersion(),
                new ArrayList<>(game.getTags()),
                game.getUrl(),
                game.getThumbnailUrl(),
                game.getCoverImageUrl(),
                game.getStatus(),
                developerEntity,
                game.getCreatedAt(),
                game.getUpdatedAt(),
                game.getBackendBundleUrl(),
                game.getFrontendBundleUrl()
        );
    }
}
