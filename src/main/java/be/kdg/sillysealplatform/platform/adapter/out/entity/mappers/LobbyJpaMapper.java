package be.kdg.sillysealplatform.platform.adapter.out.entity.mappers;

import be.kdg.sillysealplatform.platform.adapter.out.entity.LobbyJpaEntity;
import be.kdg.sillysealplatform.platform.domain.lobby.Lobby;
import be.kdg.sillysealplatform.platform.domain.value.LobbyId;
import be.kdg.sillysealplatform.platform.domain.value.LobbyKey;

public final class LobbyJpaMapper {

    private LobbyJpaMapper() {
    }

    public static Lobby fromJpa(LobbyJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        return Lobby.rehydrate(
                new LobbyId(entity.getId()),
                GameProjectionJpaMapper.fromJpa(entity.getGame()),
                entity.getStatus(),
                entity.getAiType(),
                entity.getAiDifficulty(),
                LobbyKey.from(entity.getKey())
        );
    }

    public static LobbyJpaEntity toJpa(Lobby lobby) {
        if (lobby == null) {
            return null;
        }

        return new LobbyJpaEntity(
                lobby.getId() != null ? lobby.getId().id() : null,
                GameProjectionJpaMapper.toJpa(lobby.getGame()),
                lobby.getStatus(),
                lobby.getAiType(),
                lobby.getAiDifficulty(),
                lobby.getKey() != null ? lobby.getKey().value() : null
        );
    }
}
