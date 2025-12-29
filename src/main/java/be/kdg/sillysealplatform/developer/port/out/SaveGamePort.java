package be.kdg.sillysealplatform.developer.port.out;

import be.kdg.sillysealplatform.developer.domain.game.Game;

public interface SaveGamePort {
    Game save(Game game);
}
