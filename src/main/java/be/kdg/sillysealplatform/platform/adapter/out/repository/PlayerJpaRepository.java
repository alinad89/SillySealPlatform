package be.kdg.sillysealplatform.platform.adapter.out.repository;

import be.kdg.sillysealplatform.platform.adapter.out.entity.PlayerJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface PlayerJpaRepository extends JpaRepository<PlayerJpaEntity, UUID> {
    Optional<PlayerJpaEntity> findBySub(String sub);
    List<PlayerJpaEntity> findByIdNot(UUID playerId);
    List<PlayerJpaEntity> findByUsernameContainingIgnoreCaseAndIdNot(String username, UUID playerId);
}
