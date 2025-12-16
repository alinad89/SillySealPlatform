package be.kdg.sillysealplatform.platform.domain.history;

import be.kdg.sillysealplatform.platform.domain.lobby.LobbyMembership;
import be.kdg.sillysealplatform.platform.domain.value.SessionResult;

public interface ResultRetrievalFilteringStrategy {
    boolean filter(SessionResult result, LobbyMembership membership);
}
