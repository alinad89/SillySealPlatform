package be.kdg.sillysealplatform.developer.ports.out;

import be.kdg.sillysealplatform.developer.domain.Game;

public interface SaveGamePort {
    Game save(Game game);
}
