package be.kdg.sillysealplatform.platform.port.out;

import be.kdg.sillysealplatform.platform.domain.value.Game;
import be.kdg.sillysealplatform.platform.domain.value.GameId;
import be.kdg.sillysealplatform.platform.domain.enums.GameTags;

import java.util.List;

public interface LoadGamePort {
    Game loadById(GameId gameId);
    List<Game> loadAll();
    List<Game> searchByTerm(String searchTerm);
    List<Game> findByTags(List<GameTags> tags);
    List<Game> searchByTermAndTags(String searchTerm, List<GameTags> tags);
}
