package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.domain.GameLibrary;
import be.kdg.sillysealplatform.platform.domain.Player;
import be.kdg.sillysealplatform.platform.domain.value.Game;
import be.kdg.sillysealplatform.platform.port.in.query.ListPlatformGamesWithOwnershipQuery;
import be.kdg.sillysealplatform.platform.port.in.dto.querydto.FindPlatformGamesWithOwnershipQuery;
import be.kdg.sillysealplatform.platform.port.in.dto.view.PlatformGameWithOwnershipView;
import be.kdg.sillysealplatform.platform.port.out.LoadGameLibraryPort;
import be.kdg.sillysealplatform.platform.port.out.LoadGamePort;
import be.kdg.sillysealplatform.platform.port.out.LoadPlayerPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ListPlatformGamesWithOwnershipQueryImpl implements ListPlatformGamesWithOwnershipQuery {
    private final LoadGamePort loadGamePort;
    private final LoadPlayerPort loadPlayerPort;
    private final LoadGameLibraryPort loadGameLibraryPort;

    @Override
    public List<PlatformGameWithOwnershipView> list(FindPlatformGamesWithOwnershipQuery query) {
        List<Game> loadedGames = loadGamePort.searchByTermAndTags(query.searchQuery(),query.tags());
        Player loadedPlayer = loadPlayerPort.loadPlayerBySub(query.sub());
        GameLibrary loadedGameLibrary = loadGameLibraryPort.loadByOwner(loadedPlayer.getId());
        return loadedGames.stream().map(g ->
            new PlatformGameWithOwnershipView(g,loadedGameLibrary.isGameAcquired(g.id()))).toList();
    }
}
