package be.kdg.sillysealplatform.platform.domain.history;

import be.kdg.sillysealplatform.platform.domain.lobby.LobbyMembership;
import be.kdg.sillysealplatform.platform.domain.value.SessionResult;

import java.util.UUID;

public class ExternalResultRetrievalFilteringStrategy implements ResultRetrievalFilteringStrategy {

    @Override
    public boolean filter(SessionResult result, LobbyMembership membership) {
        var resultPlayerId = UUID.fromString(result.playerExternalReference());
        return resultPlayerId.equals(membership.getMember().getId().id());
    }
}
