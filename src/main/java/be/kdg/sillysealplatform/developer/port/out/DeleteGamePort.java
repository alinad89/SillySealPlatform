package be.kdg.sillysealplatform.developer.port.out;

import be.kdg.sillysealplatform.developer.domain.game.Game;

public interface DeleteGamePort {
    void delete(Game game);
}
