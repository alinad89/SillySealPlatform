package be.kdg.sillysealplatform.platform.adapter.out.repository;

import be.kdg.sillysealplatform.platform.adapter.out.entity.GameHistoryJpaEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface GameHistoryJpaRepository extends JpaRepository<GameHistoryJpaEntity, UUID> {

    @EntityGraph(attributePaths = "sessions")
    @Query("select gh from GameHistoryJpaEntity gh join gh.sessions s where s.id = :sessionId")
    Optional<GameHistoryJpaEntity> findBySessionId(@Param("sessionId") UUID sessionId);

    @EntityGraph(attributePaths = "sessions")
    @Query("select gh from GameHistoryJpaEntity gh where gh.id = :id")
    Optional<GameHistoryJpaEntity> findWithSessionsById(@Param("id") UUID id);

    @EntityGraph(attributePaths = "sessions")
    @Query("select gh from GameHistoryJpaEntity gh where gh.id = (" +
            "select og.gameHistoryId from OwnedGameJpaEntity og where og.game.id = :gameId)")
    Optional<GameHistoryJpaEntity> findByGameId(@Param("gameId") UUID gameId);
}
