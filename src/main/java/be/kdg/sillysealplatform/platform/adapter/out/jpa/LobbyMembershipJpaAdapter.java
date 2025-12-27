package be.kdg.sillysealplatform.platform.adapter.out.jpa;

import be.kdg.sillysealplatform.platform.adapter.out.entity.mappers.LobbyMembershipJpaMapper;
import be.kdg.sillysealplatform.platform.adapter.out.repository.LobbyMembershipJpaRepository;
import be.kdg.sillysealplatform.platform.domain.lobby.LobbyMembership;
import be.kdg.sillysealplatform.platform.domain.value.LobbyId;
import be.kdg.sillysealplatform.platform.domain.value.PlayerId;
import be.kdg.sillysealplatform.platform.port.out.LoadLobbyMembershipPort;
import be.kdg.sillysealplatform.platform.port.out.SaveLobbyMembershipPort;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;

@Order(1)
@Component
@RequiredArgsConstructor
public class LobbyMembershipJpaAdapter implements LoadLobbyMembershipPort, SaveLobbyMembershipPort {

    private final LobbyMembershipJpaRepository repository;

    @Override
    public LobbyMembership loadByPlayerId(PlayerId playerId) {
        return repository.findByMember_Id(playerId.id())
                .map(LobbyMembershipJpaMapper::fromJpa)
                .orElseThrow();
    }

    @Override
    public List<LobbyMembership> loadByLobbyId(LobbyId lobbyId) {
        return repository.findByLobby_Id(lobbyId.id()).stream()
                .map(LobbyMembershipJpaMapper::fromJpa).toList();
    }

    @Override
    public LobbyMembership save(LobbyMembership lobbyMembership) {
        var saved = repository.save(LobbyMembershipJpaMapper.toJpa(lobbyMembership));
        return LobbyMembershipJpaMapper.fromJpa(saved);
    }
}
