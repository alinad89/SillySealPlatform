package be.kdg.sillysealplatform.platform.adapter.out.repository;

import be.kdg.sillysealplatform.platform.adapter.out.entity.GameLibraryJpaEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface GameLibraryJpaRepository extends JpaRepository<GameLibraryJpaEntity, UUID> {
    @EntityGraph(attributePaths = {
            "games",
            "games.game",
            "games.achievementsObtained",
            "games.game.tags",
            "games.game.achievements"
    })
    Optional<GameLibraryJpaEntity> findWithGamesById(UUID id);
}
