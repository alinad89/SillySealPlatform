package be.kdg.sillysealplatform.developer.core;

import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.domain.GameId;
import be.kdg.sillysealplatform.developer.domain.exception.GameNotFoundException;
import be.kdg.sillysealplatform.developer.ports.in.query.GameQueryPort;
import be.kdg.sillysealplatform.developer.ports.out.LoadGamePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GameQueryPortImpl implements GameQueryPort {

    private final LoadGamePort loadGamePort;

    @Override
    public List<Game> listGames() {
        return loadGamePort.loadAll();
    }


    @Override
    public List<Game> searchGames(String query) {
        if (query == null || query.isBlank()) {
            return loadGamePort.loadAll();
        }
        return loadGamePort.searchByName(query);
    }

    @Override
    public Game getGameDetails(GameId id) {
        return loadGamePort.load(id)
                .orElseThrow(() -> new GameNotFoundException(id));
    }


}
