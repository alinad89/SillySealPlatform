package be.kdg.sillysealplatform.platform.port.in.query;

import be.kdg.sillysealplatform.platform.domain.value.Game;
import be.kdg.sillysealplatform.platform.domain.value.GameId;
import be.kdg.sillysealplatform.platform.port.in.dto.querydto.FindPlatformGameQuery;

public interface GetPlatformGameQuery {
    Game get(FindPlatformGameQuery query);
}
