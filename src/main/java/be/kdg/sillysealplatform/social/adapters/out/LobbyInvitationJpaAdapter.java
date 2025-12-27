package be.kdg.sillysealplatform.social.adapters.out;

import be.kdg.sillysealplatform.social.adapters.out.entity.mappers.LobbyInvitationJpaMapper;
import be.kdg.sillysealplatform.social.adapters.out.repository.LobbyInvitationJpaRepository;
import be.kdg.sillysealplatform.social.domain.LobbyInvitation;
import be.kdg.sillysealplatform.social.domain.ids.LobbyInvitationId;
import be.kdg.sillysealplatform.social.domain.ids.PlayerId;
import be.kdg.sillysealplatform.social.ports.out.lobbyInvitation.LoadLobbyInvitationPort;
import be.kdg.sillysealplatform.social.ports.out.lobbyInvitation.SaveLobbyInvitationPort;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Order(1)
@Component
@RequiredArgsConstructor
public class LobbyInvitationJpaAdapter implements LoadLobbyInvitationPort, SaveLobbyInvitationPort {

    private final LobbyInvitationJpaRepository repository;

    @Override
    public Optional<LobbyInvitation> findById(LobbyInvitationId id) {
        return repository.findById(id.value())
                .map(LobbyInvitationJpaMapper::fromJpa);
    }

    @Override
    public List<LobbyInvitation> findAll() {
        return repository.findAll().stream()
                .map(LobbyInvitationJpaMapper::fromJpa)
                .toList();
    }

    @Override
    public List<LobbyInvitation> findByReceiver(PlayerId receiverId) {
        return repository.findByReceiverId(receiverId.value()).stream()
                .map(LobbyInvitationJpaMapper::fromJpa)
                .toList();
    }

    @Override
    public LobbyInvitation save(LobbyInvitation lobbyInvitation) {
        var entity = LobbyInvitationJpaMapper.toJpa(lobbyInvitation);
        var saved = repository.save(entity);
        return LobbyInvitationJpaMapper.fromJpa(saved);
    }
}
