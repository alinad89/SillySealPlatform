package be.kdg.sillysealplatform.platform.port.in.query;

import be.kdg.sillysealplatform.platform.domain.GameLibrary;
import be.kdg.sillysealplatform.platform.port.in.dto.querydto.QueryGameLibraryForUser;

public interface GameLibraryQuery {
    GameLibrary query(QueryGameLibraryForUser query);
}
