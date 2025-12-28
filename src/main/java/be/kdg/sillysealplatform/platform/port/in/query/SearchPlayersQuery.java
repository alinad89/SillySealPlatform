package be.kdg.sillysealplatform.platform.port.in.query;

import be.kdg.sillysealplatform.platform.domain.Player;
import be.kdg.sillysealplatform.platform.port.in.dto.querydto.SearchPlayerByUsernameQuery;

import java.util.List;

public interface SearchPlayersQuery {
    List<Player> handle(SearchPlayerByUsernameQuery query);
}
