package be.kdg.sillysealplatform.developer.domain.ports.out;

import be.kdg.sillysealplatform.developer.domain.Game;

public interface SaveGamePort {
    Game save(Game game);
}
