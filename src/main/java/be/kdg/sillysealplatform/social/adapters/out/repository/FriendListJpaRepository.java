package be.kdg.sillysealplatform.social.adapters.out.repository;

import be.kdg.sillysealplatform.social.adapters.out.entity.FriendListJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface FriendListJpaRepository extends JpaRepository<FriendListJpaEntity, UUID> {

    Optional<FriendListJpaEntity> findByOwnerId(UUID ownerId);
}
