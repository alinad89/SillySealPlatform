package be.kdg.sillysealplatform.chessanticorruption.adapter.out.repository;

import be.kdg.sillysealplatform.chessanticorruption.adapter.out.entity.LobbyProjectionJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface LobbyProjectionJpaRepository extends JpaRepository<LobbyProjectionJpaEntity, UUID> {

    @Query("""
            SELECT l FROM LobbyProjectionJpaEntity l
            JOIN l.playerIds p1
            JOIN l.playerIds p2
            WHERE p1 = :playerId1 AND p2 = :playerId2
            """)
    Optional<LobbyProjectionJpaEntity> findByPlayerIds(
            @Param("playerId1") UUID playerId1,
            @Param("playerId2") UUID playerId2
    );

    Optional<LobbyProjectionJpaEntity> findByExternalGameSessionId(String externalGameSessionId);
}
