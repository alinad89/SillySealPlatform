package be.kdg.sillysealplatform.social.adapters.out.repository;

import be.kdg.sillysealplatform.social.adapters.out.entity.PlayerProjectionJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface PlayerProjectionJpaRepository extends JpaRepository<PlayerProjectionJpaEntity, UUID> {
    Optional<PlayerProjectionJpaEntity> findByExternalReference(String externalReference);
}
