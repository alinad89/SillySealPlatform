package be.kdg.sillysealplatform.developer.adapter.out.jpa.entity.mappers;

import be.kdg.sillysealplatform.developer.adapter.out.jpa.entity.GameJpaEntity;
import be.kdg.sillysealplatform.developer.adapter.out.jpa.entity.embeddable.AchievementJpaEntity;
import be.kdg.sillysealplatform.developer.domain.game.Game;
import be.kdg.sillysealplatform.developer.domain.game.GameFactory;
import be.kdg.sillysealplatform.developer.domain.game.GamePrice;
import be.kdg.sillysealplatform.developer.domain.value.*;
import be.kdg.sillysealplatform.developer.domain.value.id.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.value.id.GameId;

import java.util.ArrayList;

public final class GameJpaMapper {

    private GameJpaMapper() {}

    /* ---------- JPA → Domain ---------- */
    public static Game fromJpa(GameJpaEntity entity) {
        if (entity == null) return null;

        var achievements = entity.getAchievements().stream()
                .map(AchievementJpaMapper::fromJpa)
                .toList();

        return GameFactory.rehydrate(
                new GameId(entity.getId()),
                entity.getDeveloperId() != null ? new DeveloperId(entity.getDeveloperId()) : null,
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
                entity.getStatus(),
                entity.getCreatedAt(),
                entity.getUpdatedAt(),
                new ArrayList<>(achievements),
                entity.getPrice() != null ? new GamePrice(entity.getPrice()) : null,
                entity.getApiKey() != null ? new DeveloperApiKey(entity.getApiKey()) : null
        );
    }

    /* ---------- Domain → JPA ---------- */
    public static GameJpaEntity toJpa(Game game) {
        if (game == null) return null;

        var gameId = game.getId() != null ? game.getId().id() : null;
        var developerId = game.getDeveloperId() != null ? game.getDeveloperId().id() : null;
        var price = game.getPrice() != null ? game.getPrice().amount() : null;
        var apiKey = game.getApiKey() != null ? game.getApiKey().key() : null;

        // 1) Construct GameJpaEntity without children first
        GameJpaEntity entity = new GameJpaEntity(
                gameId,
                developerId,
                apiKey,
                price,
                game.getName(),
                game.getDescription(),
                game.getRules(),
                game.getShortDescription(),
                game.getVersion(),
                new ArrayList<>(game.getTags()),
                game.getUrl(),
                new ArrayList<>(),
                game.getThumbnailUrl(),
                game.getCoverImageUrl(),
                game.getStatus(),
                game.getCreatedAt(),
                game.getUpdatedAt(),
                game.getBackendBundleUrl()
        );

        if (game.getAchievements() != null) {
            for (Achievement ach : game.getAchievements()) {
                AchievementJpaEntity achEntity =
                        AchievementJpaMapper.toJpa(ach, entity);
                entity.getAchievements().add(achEntity);
            }
        }

        return entity;
    }
}
