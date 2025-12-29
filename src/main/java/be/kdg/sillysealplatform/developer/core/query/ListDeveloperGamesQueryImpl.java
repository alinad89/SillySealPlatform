package be.kdg.sillysealplatform.developer.core.query;

import be.kdg.sillysealplatform.developer.domain.value.id.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.game.Game;
import be.kdg.sillysealplatform.developer.port.in.query.ListDeveloperGamesQuery;
import be.kdg.sillysealplatform.developer.port.out.LoadGamePort;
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