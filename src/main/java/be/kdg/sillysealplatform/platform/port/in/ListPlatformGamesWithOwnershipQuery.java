package be.kdg.sillysealplatform.platform.port.in;

import be.kdg.sillysealplatform.platform.port.in.query.FindPlatformGamesWithOwnershipQuery;
import be.kdg.sillysealplatform.platform.port.in.query.PlatformGameWithOwnershipView;

import java.util.List;

public interface ListPlatformGamesWithOwnershipQuery {
    List<PlatformGameWithOwnershipView> list(FindPlatformGamesWithOwnershipQuery query);
}
