package be.kdg.sillysealplatform.developer.ports.out;

import be.kdg.sillysealplatform.developer.domain.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.domain.GameId;

import java.util.List;
import java.util.Optional;


public interface LoadGamePort {
    Optional<Game> load(GameId id);
    List<Game> loadAll();
    List<Game> searchByName(String query);
    List<Game> findByDeveloperId(DeveloperId developerId);
}
