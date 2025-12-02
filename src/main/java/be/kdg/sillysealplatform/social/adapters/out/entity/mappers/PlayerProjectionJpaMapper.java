package be.kdg.sillysealplatform.social.adapters.out.entity.mappers;

import be.kdg.sillysealplatform.social.adapters.out.entity.PlayerProjectionJpaEntity;
import be.kdg.sillysealplatform.social.domain.ExternalPlayerReference;
import be.kdg.sillysealplatform.social.domain.PlayerProjection;
import be.kdg.sillysealplatform.social.domain.ids.PlayerId;

public class PlayerProjectionJpaMapper {

    private PlayerProjectionJpaMapper() {
    }

    public static PlayerProjection fromJpa(PlayerProjectionJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        return new PlayerProjection(
                PlayerId.of(entity.getId()),
                ExternalPlayerReference.of(entity.getExternalReference()),
                entity.getUsername(),
                entity.getEmail()
        );
    }

    public static PlayerProjectionJpaEntity toJpa(PlayerProjection projection) {
        if (projection == null) {
            return null;
        }

        return new PlayerProjectionJpaEntity(
                projection.id().value(),
                projection.username(),
                projection.externalReference().value(),
                projection.email()
        );
    }
}
