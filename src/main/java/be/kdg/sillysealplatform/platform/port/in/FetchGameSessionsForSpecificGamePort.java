package be.kdg.sillysealplatform.platform.port.in;

import be.kdg.sillysealplatform.platform.domain.GameSession;
import be.kdg.sillysealplatform.platform.port.in.query.FetchGameSessionsQuery;

import java.util.List;

public interface FetchGameSessionsForSpecificGamePort {
    List<GameSession> handle(FetchGameSessionsQuery query);
}
