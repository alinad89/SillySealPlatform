package be.kdg.sillysealplatform.developer.adapter.out.jpa.repository;

import be.kdg.sillysealplatform.developer.adapter.out.jpa.entity.AdministratorJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface AdminJpaRepository extends JpaRepository<AdministratorJpaEntity, UUID> {
    Optional<AdministratorJpaEntity> findBySub(String sub);
}
