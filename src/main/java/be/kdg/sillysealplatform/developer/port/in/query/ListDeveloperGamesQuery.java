package be.kdg.sillysealplatform.developer.port.in.query;

import be.kdg.sillysealplatform.developer.domain.value.id.ExternalUserReference;
import be.kdg.sillysealplatform.developer.domain.game.Game;

import java.util.List;

public interface ListDeveloperGamesQuery {
    List<Game> listGamesForDeveloper(ExternalUserReference developerReference);
}
