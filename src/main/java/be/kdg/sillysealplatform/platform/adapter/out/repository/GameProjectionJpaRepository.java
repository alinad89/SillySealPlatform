package be.kdg.sillysealplatform.platform.adapter.out.repository;

import be.kdg.sillysealplatform.platform.adapter.out.entity.GameProjectionJpaEntity;
import be.kdg.sillysealplatform.platform.domain.enums.GameTags;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.UUID;
import java.util.List;

@Repository
public interface GameProjectionJpaRepository extends JpaRepository<GameProjectionJpaEntity, UUID> {
    @Query("""
            SELECT DISTINCT g
            FROM GameProjectionJpaEntity g
            WHERE LOWER(g.name) LIKE LOWER(CONCAT('%', :search, '%'))
               OR LOWER(g.description) LIKE LOWER(CONCAT('%', :search, '%'))
               OR LOWER(g.shortDescription) LIKE LOWER(CONCAT('%', :search, '%'))
            """)
    List<GameProjectionJpaEntity> searchByTerm(String search);

    @Query("""
            SELECT DISTINCT g
            FROM GameProjectionJpaEntity g
            JOIN g.tags t
            WHERE t IN :tags
            """)
    List<GameProjectionJpaEntity> findByAnyTag(List<GameTags> tags);

    @Query("""
            SELECT DISTINCT g
            FROM GameProjectionJpaEntity g
            JOIN g.tags t
            WHERE t IN :tags AND (
                LOWER(g.name) LIKE LOWER(CONCAT('%', :search, '%'))
                OR LOWER(g.description) LIKE LOWER(CONCAT('%', :search, '%'))
                OR LOWER(g.shortDescription) LIKE LOWER(CONCAT('%', :search, '%'))
            )
            """)
    List<GameProjectionJpaEntity> searchByTermAndTags(String search, List<GameTags> tags);
}
