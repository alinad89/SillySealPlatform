package be.kdg.sillysealplatform.developer.adapters.out.repository;

import be.kdg.sillysealplatform.developer.adapters.out.entity.GameJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface GameJpaRepository extends JpaRepository<GameJpaEntity, UUID> {
    List<GameJpaEntity> findByNameContainingIgnoreCase(String namePart);
    List<GameJpaEntity> findByDeveloperId(UUID developerId);
}
