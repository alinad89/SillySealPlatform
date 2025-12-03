package be.kdg.sillysealplatform.platform.adapter.out;

import be.kdg.sillysealplatform.platform.adapter.out.entity.mappers.LobbyJpaMapper;
import be.kdg.sillysealplatform.platform.adapter.out.repository.LobbyJpaRepository;
import be.kdg.sillysealplatform.platform.domain.Lobby;
import be.kdg.sillysealplatform.platform.port.out.SaveLobbyPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LobbyJpaAdapter implements SaveLobbyPort {

    private final LobbyJpaRepository repository;

    @Override
    public Lobby save(Lobby lobby) {
        var saved = repository.save(LobbyJpaMapper.toJpa(lobby));
        return LobbyJpaMapper.fromJpa(saved);
    }
}
