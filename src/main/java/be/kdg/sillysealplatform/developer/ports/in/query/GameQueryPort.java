package be.kdg.sillysealplatform.developer.ports.in.query;

import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.domain.GameId;

import java.util.List;
//todo refactor into separate queries
public interface GameQueryPort {
    List<Game> listGames();
    List<Game> searchGames(String query);
    Game getGameDetails(GameId id);
}
