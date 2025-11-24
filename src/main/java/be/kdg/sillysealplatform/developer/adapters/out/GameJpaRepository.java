package be.kdg.sillysealplatform.developer.adapters.out;

import be.kdg.sillysealplatform.developer.adapters.out.entity.GameJpaEntity;
import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.domain.GameStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface GameJpaRepository extends JpaRepository<GameJpaEntity, UUID> {
    boolean existsByKey(String key);
    List<GameJpaEntity> findByDeveloperId(UUID developerId);
}
