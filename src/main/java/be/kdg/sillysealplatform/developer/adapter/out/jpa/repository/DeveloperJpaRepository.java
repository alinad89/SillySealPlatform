package be.kdg.sillysealplatform.developer.adapter.out.jpa.repository;

import be.kdg.sillysealplatform.developer.adapter.out.jpa.entity.DeveloperJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface DeveloperJpaRepository extends JpaRepository<DeveloperJpaEntity, UUID> {

    Optional<DeveloperJpaEntity> findByEmail(String email);
    Optional<DeveloperJpaEntity> findByExternalReference(String externalReference);
    boolean existsByEmail(String email);
}
