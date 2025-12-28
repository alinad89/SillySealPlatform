package be.kdg.sillysealplatform.developer.adapter.out.jpa.repository;

import be.kdg.sillysealplatform.developer.adapter.out.jpa.entity.GameJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface GameJpaRepository extends JpaRepository<GameJpaEntity, UUID> {
    List<GameJpaEntity> findByNameContainingIgnoreCase(String namePart);
    List<GameJpaEntity> findByDeveloperId(UUID developerId);
}
