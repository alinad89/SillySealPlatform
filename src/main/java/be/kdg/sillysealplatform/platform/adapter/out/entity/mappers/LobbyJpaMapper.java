package be.kdg.sillysealplatform.platform.adapter.out.entity.mappers;

import be.kdg.sillysealplatform.platform.adapter.out.entity.LobbyJpaEntity;
import be.kdg.sillysealplatform.platform.domain.Lobby;
import be.kdg.sillysealplatform.platform.domain.value.LobbyId;
import be.kdg.sillysealplatform.platform.domain.value.LobbyKey;
import be.kdg.sillysealplatform.platform.domain.value.PlayerId;

import java.util.ArrayList;
import java.util.UUID;

public final class LobbyJpaMapper {

    private LobbyJpaMapper() {
    }

    public static Lobby fromJpa(LobbyJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        var players = entity.getPlayers() != null
                ? entity.getPlayers().stream()
                    .map(PlayerId::new)
                    .toList()
                : new ArrayList<PlayerId>();

        return Lobby.rehydrate(
                new LobbyId(entity.getId()),
                new ArrayList<>(players),
                GameProjectionJpaMapper.fromJpa(entity.getGame()),
                entity.getStatus(),
                entity.isWithAi(),
                LobbyKey.from(entity.getKey())
        );
    }

    public static LobbyJpaEntity toJpa(Lobby lobby) {
        if (lobby == null) {
            return null;
        }

        var players = lobby.getPlayers() != null
                ? lobby.getPlayers().stream()
                    .map(PlayerId::id)
                    .toList()
                : new ArrayList<UUID>();

        return new LobbyJpaEntity(
                lobby.getId() != null ? lobby.getId().id() : null,
                new ArrayList<>(players),
                GameProjectionJpaMapper.toJpa(lobby.getGame()),
                lobby.getStatus(),
                lobby.isWithAi(),
                lobby.getKey() != null ? lobby.getKey().value() : null
        );
    }
}
