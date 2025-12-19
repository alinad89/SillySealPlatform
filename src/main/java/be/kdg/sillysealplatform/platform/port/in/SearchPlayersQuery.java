package be.kdg.sillysealplatform.platform.port.in;

import be.kdg.sillysealplatform.platform.domain.Player;
import be.kdg.sillysealplatform.platform.port.in.query.SearchPlayerByUsernameQuery;

import java.util.List;

public interface SearchPlayersQuery {
    List<Player> handle(SearchPlayerByUsernameQuery query);
}
