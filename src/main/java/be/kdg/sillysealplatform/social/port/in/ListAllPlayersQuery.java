package be.kdg.sillysealplatform.social.port.in;

import be.kdg.sillysealplatform.social.domain.PlayerProjection;

import java.util.List;

public interface ListAllPlayersQuery {
    List<PlayerProjection> listAllPlayers();
}
