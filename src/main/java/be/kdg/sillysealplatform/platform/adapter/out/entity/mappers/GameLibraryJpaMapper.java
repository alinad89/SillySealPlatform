package be.kdg.sillysealplatform.platform.adapter.out.entity.mappers;

import be.kdg.sillysealplatform.platform.adapter.out.entity.GameLibraryJpaEntity;
import be.kdg.sillysealplatform.platform.adapter.out.entity.OwnedGameJpaEntity;
import be.kdg.sillysealplatform.platform.domain.GameLibrary;
import be.kdg.sillysealplatform.platform.domain.value.GameLibraryId;

import java.util.ArrayList;

public final class GameLibraryJpaMapper {

    private GameLibraryJpaMapper() {
    }

    public static GameLibrary fromJpa(GameLibraryJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        var games = entity.getGames().stream()
                .map(OwnedGameJpaMapper::fromJpa)
                .toList();

        return GameLibrary.rehydrate(
                new GameLibraryId(entity.getId()),
                new ArrayList<>(games)
        );
    }

    public static GameLibraryJpaEntity toJpa(GameLibrary gameLibrary) {
        if (gameLibrary == null) {
            return null;
        }

        var gameList = gameLibrary.getGames() != null
                ? gameLibrary.getGames().stream()
                    .map(OwnedGameJpaMapper::toJpa)
                    .toList()
                : new ArrayList<OwnedGameJpaEntity>();

        var entity = new GameLibraryJpaEntity(
                gameLibrary.getId() != null ? gameLibrary.getId().id() : null,
                new ArrayList<>()
        );

        entity.getGames().addAll(gameList);
        return entity;
    }
}
