package be.kdg.sillysealplatform.platform.port.in;

import be.kdg.sillysealplatform.platform.domain.GameLibrary;
import be.kdg.sillysealplatform.platform.port.in.query.QueryGameLibraryForUser;

public interface GameLibraryQuery {
    GameLibrary query(QueryGameLibraryForUser query);
}
