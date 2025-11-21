package be.kdg.sillysealplatform.developer.domain.ports.out;

import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.domain.GameId;
import java.util.Optional;


public interface LoadGamePort {
    Optional<Game> load(GameId id);
}
