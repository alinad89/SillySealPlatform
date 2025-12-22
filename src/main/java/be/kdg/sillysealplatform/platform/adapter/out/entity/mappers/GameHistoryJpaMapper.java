package be.kdg.sillysealplatform.platform.adapter.out.entity.mappers;

import be.kdg.sillysealplatform.platform.adapter.out.entity.GameHistoryJpaEntity;
import be.kdg.sillysealplatform.platform.adapter.out.entity.GameSessionJpaEntity;
import be.kdg.sillysealplatform.platform.domain.GameHistory;
import be.kdg.sillysealplatform.platform.domain.value.GameHistoryId;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public final class GameHistoryJpaMapper {

    private GameHistoryJpaMapper() {
    }

    public static GameHistory fromJpa(GameHistoryJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        var sessions = entity.getSessions().stream()
                .map(GameSessionJpaMapper::fromJpa)
                .filter(Objects::nonNull)
                .toList();

        return GameHistory.rehydrate(
                new GameHistoryId(entity.getId()),
                new ArrayList<>(sessions)
        );
    }

    public static GameHistoryJpaEntity toJpa(GameHistory history) {
        if (history == null) {
            return null;
        }

        var historyEntity = new GameHistoryJpaEntity(
                history.getId() != null ? history.getId().id() : null,
                new HashSet<>()
        );

        Set<GameSessionJpaEntity> mappedSessions = history.getSessions() != null
                ? history.getSessions().stream()
                    .map(GameSessionJpaMapper::toJpa)
                    .collect(Collectors.toSet())
                : new HashSet<>();

        historyEntity.getSessions().addAll(mappedSessions);
        return historyEntity;
    }
}
