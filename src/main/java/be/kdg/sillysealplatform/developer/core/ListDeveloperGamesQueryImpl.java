package be.kdg.sillysealplatform.developer.core;

import be.kdg.sillysealplatform.developer.domain.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.ports.in.query.ListDeveloperGamesQuery;
import be.kdg.sillysealplatform.developer.ports.out.LoadGamePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListDeveloperGamesQueryImpl implements ListDeveloperGamesQuery {

    private final LoadGamePort loadGamePort;

    @Override
    public List<Game> listGamesForDeveloper(DeveloperId developerId) {
        return loadGamePort.findByDeveloperId(developerId);
    }
}