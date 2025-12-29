package be.kdg.sillysealplatform.social.adapter.out.repository;

import be.kdg.sillysealplatform.social.adapter.out.entity.FriendRequestJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface FriendRequestJpaRepository extends JpaRepository<FriendRequestJpaEntity, UUID> {
}
