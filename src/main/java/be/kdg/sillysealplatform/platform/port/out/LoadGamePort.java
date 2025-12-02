package be.kdg.sillysealplatform.platform.port.out;

import be.kdg.sillysealplatform.platform.domain.value.Game;
import be.kdg.sillysealplatform.platform.domain.value.GameId;

public interface LoadGamePort {
    Game loadById(GameId gameId);
}
