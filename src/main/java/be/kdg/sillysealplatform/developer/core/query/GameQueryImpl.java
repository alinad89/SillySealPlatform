package be.kdg.sillysealplatform.developer.core.query;

import be.kdg.sillysealplatform.developer.domain.game.Game;
import be.kdg.sillysealplatform.developer.domain.value.id.GameId;
import be.kdg.sillysealplatform.developer.domain.exception.GameNotFoundException;
import be.kdg.sillysealplatform.developer.port.in.query.GameQueryPort;
import be.kdg.sillysealplatform.developer.port.out.LoadGamePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GameQueryImpl implements GameQueryPort {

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
