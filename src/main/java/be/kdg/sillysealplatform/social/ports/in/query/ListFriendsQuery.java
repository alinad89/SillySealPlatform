package be.kdg.sillysealplatform.social.ports.in.query;

import be.kdg.sillysealplatform.social.domain.PlayerProjection;

import java.util.List;
import java.util.UUID;

public interface ListFriendsQuery {
    List<PlayerProjection> listFriendsForPlayer(UUID playerId);
}
