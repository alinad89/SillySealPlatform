package be.kdg.sillysealplatform.platform.adapter.out.entity.mappers;

import be.kdg.sillysealplatform.platform.adapter.out.entity.GameHistoryJpaEntity;
import be.kdg.sillysealplatform.platform.adapter.out.entity.GameSessionJpaEntity;
import be.kdg.sillysealplatform.platform.domain.GameSession;
import be.kdg.sillysealplatform.platform.domain.value.GameSessionId;

public final class GameSessionJpaMapper {

    private GameSessionJpaMapper() {
    }

    public static GameSession fromJpa(GameSessionJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        return GameSession.rehydrate(
                new GameSessionId(entity.getId()),
                entity.getDate(),
                entity.getResult()
        );
    }

    public static GameSessionJpaEntity toJpa(GameSession session, GameHistoryJpaEntity history) {
        if (session == null) {
            return null;
        }

        var mapped = new GameSessionJpaEntity(
                session.getId() != null ? session.getId().id() : null,
                session.getDate(),
                session.getResult(),
                history
        );
        return mapped;
    }
}
