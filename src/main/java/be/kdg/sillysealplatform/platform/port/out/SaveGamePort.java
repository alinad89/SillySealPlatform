package be.kdg.sillysealplatform.platform.port.out;

import be.kdg.sillysealplatform.platform.domain.value.Game;

public interface SaveGamePort {
    Game save(Game game);
}
