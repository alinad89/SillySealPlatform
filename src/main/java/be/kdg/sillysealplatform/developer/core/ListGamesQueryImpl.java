package be.kdg.sillysealplatform.developer.core;

import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.ports.in.query.ListGamesQuery;
import be.kdg.sillysealplatform.developer.ports.out.LoadGamePort;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListGamesQueryImpl implements ListGamesQuery {

    private final LoadGamePort loadGamePort;

    @Override
    public List<Game> listGames() {
        return loadGamePort.loadAll();
    }


}
