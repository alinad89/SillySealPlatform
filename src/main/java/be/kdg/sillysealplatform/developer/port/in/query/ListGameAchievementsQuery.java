package be.kdg.sillysealplatform.developer.port.in.query;

import be.kdg.sillysealplatform.developer.domain.value.Achievement;
import be.kdg.sillysealplatform.developer.domain.value.id.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.value.id.GameId;

import java.util.List;

public interface ListGameAchievementsQuery {
    List<Achievement> list(GameId gameId, DeveloperId developerId);
}
