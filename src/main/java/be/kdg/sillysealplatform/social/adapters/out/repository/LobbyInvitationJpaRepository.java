package be.kdg.sillysealplatform.social.adapters.out.repository;

import be.kdg.sillysealplatform.social.adapters.out.entity.LobbyInvitationJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface LobbyInvitationJpaRepository extends JpaRepository<LobbyInvitationJpaEntity, UUID> {
}
