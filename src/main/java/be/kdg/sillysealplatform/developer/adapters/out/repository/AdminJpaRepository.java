package be.kdg.sillysealplatform.developer.adapters.out.repository;

import be.kdg.sillysealplatform.developer.adapters.out.entity.AdministratorJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AdminJpaRepository extends JpaRepository<AdministratorJpaEntity, UUID> {
}
