package be.kdg.sillysealplatform.developer.port.out;

import be.kdg.sillysealplatform.developer.domain.value.id.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.game.Game;
import be.kdg.sillysealplatform.developer.domain.value.id.GameId;

import java.util.List;
import java.util.Optional;


public interface LoadGamePort {
    Optional<Game> load(GameId id);
    List<Game> loadAll();
    List<Game> searchByName(String query);
    List<Game> findByDeveloperId(DeveloperId developerId);
}
