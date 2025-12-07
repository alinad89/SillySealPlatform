package be.kdg.sillysealplatform.social.core;

import be.kdg.sillysealplatform.social.domain.PlayerProjection;
import be.kdg.sillysealplatform.social.ports.in.ListAllPlayersQuery;
import be.kdg.sillysealplatform.social.ports.out.playerProjection.LoadPlayerProjectionPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ListAllPlayersQueryImpl implements ListAllPlayersQuery {

    private final LoadPlayerProjectionPort loadPlayerProjectionPort;

    @Override
    public List<PlayerProjection> listAllPlayers() {
        return loadPlayerProjectionPort.findAll();
    }
}
