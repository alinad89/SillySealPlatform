package be.kdg.sillysealplatform.platform.adapter.out.entity.mappers;

import be.kdg.sillysealplatform.platform.adapter.out.entity.OwnedGameJpaEntity;
import be.kdg.sillysealplatform.platform.domain.value.AchievementId;
import be.kdg.sillysealplatform.platform.domain.value.GameHistoryId;
import be.kdg.sillysealplatform.platform.domain.value.OwnedGame;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.UUID;

public final class OwnedGameJpaMapper {

    private OwnedGameJpaMapper() {
    }

    public static OwnedGame fromJpa(OwnedGameJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        var achievements = entity.getAchievementsObtained().stream()
                .map(AchievementId::new)
                .toList();

        return new OwnedGame(
                GameProjectionJpaMapper.fromJpa(entity.getGame()),
                entity.isFavourite(),
                new ArrayList<>(achievements),
                new GameHistoryId(entity.getGameHistoryId())
        );
    }

    public static OwnedGameJpaEntity toJpa(OwnedGame ownedGame) {
        if (ownedGame == null) {
            return null;
        }

        var achievements = ownedGame.achievementsObtained() != null
                ? ownedGame.achievementsObtained().stream()
                    .map(AchievementId::id)
                    .toList()
                : new ArrayList<UUID>();

        return new OwnedGameJpaEntity(
                null,
                GameProjectionJpaMapper.toJpa(ownedGame.game()),
                ownedGame.favourite(),
                new HashSet<>(achievements),
                ownedGame.gameHistoryId().id()
        );
    }
}
