package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.domain.Player;
import be.kdg.sillysealplatform.platform.port.in.SearchPlayersQuery;
import be.kdg.sillysealplatform.platform.port.in.query.SearchPlayerByUsernameQuery;
import be.kdg.sillysealplatform.platform.port.out.LoadPlayerPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SearchPlayersQueryImpl implements SearchPlayersQuery {
    private final LoadPlayerPort loadPlayerPort;

    @Override
    public List<Player> handle(SearchPlayerByUsernameQuery query) {
        Player currentPlayer = loadPlayerPort.loadPlayerBySub(query.currentUserSub());
        return loadPlayerPort.loadAllPlayersExceptCurrentByUsername(currentPlayer, query.username());
    }
}
