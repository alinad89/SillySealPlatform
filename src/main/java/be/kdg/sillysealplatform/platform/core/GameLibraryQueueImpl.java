package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.domain.GameLibrary;
import be.kdg.sillysealplatform.platform.port.in.query.GameLibraryQuery;
import be.kdg.sillysealplatform.platform.port.in.dto.querydto.QueryGameLibraryForUser;
import be.kdg.sillysealplatform.platform.port.out.LoadGameLibraryPort;
import be.kdg.sillysealplatform.platform.port.out.LoadPlayerPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GameLibraryQueueImpl implements GameLibraryQuery {
    private final LoadGameLibraryPort loadGameLibraryPort;
    private final LoadPlayerPort loadPlayerPort;

    @Override
    public GameLibrary query(QueryGameLibraryForUser query) {
        var loadedPlayer = loadPlayerPort.loadPlayerBySub(query.subjectId());
        return loadGameLibraryPort.loadByOwner(loadedPlayer.getId());
    }
}
