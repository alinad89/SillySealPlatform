package be.kdg.sillysealplatform.social.ports.out.playerProjection;

import be.kdg.sillysealplatform.social.domain.ExternalPlayerReference;
import be.kdg.sillysealplatform.social.domain.PlayerProjection;
import be.kdg.sillysealplatform.social.domain.ids.PlayerId;

import java.util.List;
import java.util.Optional;

public interface LoadPlayerProjectionPort {
    Optional<PlayerProjection> findById(PlayerId id);
    Optional<PlayerProjection> findByExternalReference(ExternalPlayerReference externalReference);
    List<PlayerProjection> findAll();
}
