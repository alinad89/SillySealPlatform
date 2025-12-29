package be.kdg.sillysealplatform.platform.port.in.query;

import be.kdg.sillysealplatform.platform.port.in.dto.querydto.FindPlatformGamesWithOwnershipQuery;
import be.kdg.sillysealplatform.platform.port.in.dto.view.PlatformGameWithOwnershipView;

import java.util.List;

public interface ListPlatformGamesWithOwnershipQuery {
    List<PlatformGameWithOwnershipView> list(FindPlatformGamesWithOwnershipQuery query);
}
