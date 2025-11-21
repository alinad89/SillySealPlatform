package be.kdg.sillysealplatform.developer.adapters.out;

import be.kdg.sillysealplatform.developer.adapters.out.entity.DeveloperJpaEntity;
import be.kdg.sillysealplatform.developer.domain.Developer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface DeveloperJpaRepository extends JpaRepository<DeveloperJpaEntity, UUID> {

    Optional<DeveloperJpaEntity> findByEmail(String email);
    boolean existsByEmail(String email);
}
