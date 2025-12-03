package be.kdg.sillysealplatform.platform.adapter.out.repository;

import be.kdg.sillysealplatform.platform.adapter.out.entity.GameProjectionJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface GameProjectionJpaRepository extends JpaRepository<GameProjectionJpaEntity, UUID> {
}
