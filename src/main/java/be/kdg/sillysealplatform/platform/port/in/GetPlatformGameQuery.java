package be.kdg.sillysealplatform.platform.port.in;

import be.kdg.sillysealplatform.platform.domain.value.Game;
import be.kdg.sillysealplatform.platform.domain.value.GameId;
import be.kdg.sillysealplatform.platform.port.in.query.FindPlatformGameQuery;

public interface GetPlatformGameQuery {
    Game get(FindPlatformGameQuery query);
}
