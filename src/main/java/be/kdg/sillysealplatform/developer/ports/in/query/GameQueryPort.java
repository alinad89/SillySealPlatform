package be.kdg.sillysealplatform.developer.ports.in.query;

import be.kdg.sillysealplatform.developer.domain.Game;

import java.util.List;

public interface GameQueryPort {
    List<Game> listGames();
    List<Game> searchGames(String query);
}
