package be.kdg.sillysealplatform.chessanticorruption.adapter.out.entity.mappers;

import be.kdg.sillysealplatform.chessanticorruption.adapter.out.entity.LobbyProjectionJpaEntity;
import be.kdg.sillysealplatform.chessanticorruption.domain.LobbyProjection;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

@Component
public class LobbyProjectionJpaMapper {

    public LobbyProjectionJpaEntity toEntity(LobbyProjection domain) {
        LobbyProjectionJpaEntity entity = new LobbyProjectionJpaEntity();
        entity.setLobbyId(domain.getLobbyId());
        entity.setPlayerIds(new ArrayList<>(domain.getPlayerIds()));
        entity.setExternalGameSessionId(domain.getExternalGameSessionId());
        return entity;
    }

    public LobbyProjection toDomain(LobbyProjectionJpaEntity entity) {
        LobbyProjection projection = new LobbyProjection(entity.getLobbyId(), entity.getPlayerIds());
        projection.setExternalGameSessionId(entity.getExternalGameSessionId());
        return projection;
    }
}
