package be.kdg.sillysealplatform.platform.port.in.query;

import be.kdg.sillysealplatform.platform.domain.GameSession;
import be.kdg.sillysealplatform.platform.port.in.dto.querydto.FetchGameSessionsQuery;

import java.util.List;

public interface FetchGameSessionsForSpecificGamePort {
    List<GameSession> handle(FetchGameSessionsQuery query);
}
