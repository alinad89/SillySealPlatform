package be.kdg.sillysealplatform.developer.ports.in.query;

import be.kdg.sillysealplatform.developer.domain.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.Game;

import java.util.List;

public interface ListDeveloperGamesQuery {
    List<Game> listGamesForDeveloper(DeveloperId developerId);
}
