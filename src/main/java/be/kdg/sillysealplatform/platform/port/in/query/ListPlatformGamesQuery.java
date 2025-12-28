package be.kdg.sillysealplatform.platform.port.in.query;

import be.kdg.sillysealplatform.platform.domain.enums.GameTags;
import be.kdg.sillysealplatform.platform.domain.value.Game;
import be.kdg.sillysealplatform.platform.port.in.dto.querydto.FindPlatformGamesQuery;

import java.util.List;

public interface ListPlatformGamesQuery {
    List<Game> list(FindPlatformGamesQuery query);
}
