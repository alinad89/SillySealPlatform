package be.kdg.sillysealplatform.platform.domain.history;

import be.kdg.sillysealplatform.platform.domain.lobby.LobbyMembership;
import be.kdg.sillysealplatform.platform.domain.value.SessionResult;

public class SelfHostedResultRetrievalFilteringStrategy implements ResultRetrievalFilteringStrategy
{
    @Override
    public boolean filter(SessionResult result, LobbyMembership membership) {
        return result.playerExternalReference().equals(membership.getMember().getSub());
    }
}
