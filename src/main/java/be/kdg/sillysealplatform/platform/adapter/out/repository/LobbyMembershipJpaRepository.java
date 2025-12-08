package be.kdg.sillysealplatform.platform.adapter.out.repository;

import be.kdg.sillysealplatform.platform.adapter.out.entity.LobbyMembershipJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface LobbyMembershipJpaRepository extends JpaRepository<LobbyMembershipJpaEntity, UUID> {
    Optional<LobbyMembershipJpaEntity> findByMember_Id(UUID memberId);
    List<LobbyMembershipJpaEntity> findByLobby_Id(UUID lobbyId);
}
