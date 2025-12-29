package be.kdg.sillysealplatform.chessanticorruption.adapter.out;

import be.kdg.sillysealplatform.chessanticorruption.adapter.out.entity.mappers.LobbyProjectionJpaMapper;
import be.kdg.sillysealplatform.chessanticorruption.adapter.out.repository.LobbyProjectionJpaRepository;
import be.kdg.sillysealplatform.chessanticorruption.domain.LobbyProjection;
import be.kdg.sillysealplatform.chessanticorruption.port.out.LoadLobbyProjectionPort;
import be.kdg.sillysealplatform.chessanticorruption.port.out.SaveLobbyProjectionPort;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Order(1)
@Component
@RequiredArgsConstructor
public class LobbyProjectionAdapter implements SaveLobbyProjectionPort, LoadLobbyProjectionPort {

    private final LobbyProjectionJpaRepository repository;
    private final LobbyProjectionJpaMapper mapper;

    @Override
    public void save(LobbyProjection lobbyProjection) {
        repository.save(mapper.toEntity(lobbyProjection));
    }

    @Override
    public void deleteByLobbyId(UUID lobbyId) {
        repository.deleteById(lobbyId);
    }

    @Override
    public Optional<LobbyProjection> findByPlayerIds(UUID playerId1, UUID playerId2) {
        return repository.findByPlayerIds(playerId1, playerId2).map(mapper::toDomain);
    }

    @Override
    public Optional<LobbyProjection> findBySessionId(UUID sessionId) {
        return repository.findByExternalGameSessionId(sessionId.toString()).map(mapper::toDomain);
    }
}
