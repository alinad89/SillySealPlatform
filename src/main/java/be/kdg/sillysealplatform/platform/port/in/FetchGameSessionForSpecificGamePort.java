package be.kdg.sillysealplatform.platform.port.in;

import be.kdg.sillysealplatform.platform.domain.GameSession;
import be.kdg.sillysealplatform.platform.port.in.query.FetchGameSessionQuery;
import be.kdg.sillysealplatform.platform.port.in.query.FetchGameSessionsQuery;

import java.util.List;

public interface FetchGameSessionForSpecificGamePort {
    GameSession handle(FetchGameSessionQuery query);
}
