package be.kdg.sillysealplatform.platform.adapter.out.entity.mappers;

import be.kdg.sillysealplatform.platform.adapter.out.entity.PlayerJpaEntity;
import be.kdg.sillysealplatform.platform.domain.Player;
import be.kdg.sillysealplatform.platform.domain.value.ExternalPlayerReference;
import be.kdg.sillysealplatform.platform.domain.value.GameLibraryId;
import be.kdg.sillysealplatform.platform.domain.value.PlayerId;

public class PlayerJpaMapper {

    private PlayerJpaMapper() {
    }

    public static Player fromJpa(PlayerJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        return Player.rehydrate(
                PlayerId.of(entity.getId()),
                entity.getUsername(),
                entity.getEmail(),
                GameLibraryId.of(entity.getGameLibrary()),
                entity.getHistory(),
                ExternalPlayerReference.of(entity.getSub())
        );
    }

    public static PlayerJpaEntity toJpa(Player player) {
        if (player == null) {
            return null;
        }

        return new PlayerJpaEntity(
                player.getId() != null ? player.getId().id() : null,
                player.getExternalReference().value(),
                player.getUsername(),
                player.getEmail(),
                player.getGameLibrary().id(),
                player.getHistory()
        );
    }
}
