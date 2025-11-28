package be.kdg.sillysealplatform.developer.ports.in.query;

import be.kdg.sillysealplatform.developer.domain.Achievement;
import be.kdg.sillysealplatform.developer.domain.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.GameId;

import java.util.List;

public interface ListGameAchievementsQuery {
    List<Achievement> list(GameId gameId, DeveloperId developerId);
}
