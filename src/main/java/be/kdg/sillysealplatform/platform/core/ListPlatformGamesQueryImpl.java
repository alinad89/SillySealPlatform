package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.domain.enums.GameTags;
import be.kdg.sillysealplatform.platform.domain.value.Game;
import be.kdg.sillysealplatform.platform.port.in.query.ListPlatformGamesQuery;
import be.kdg.sillysealplatform.platform.port.in.dto.querydto.FindPlatformGamesQuery;
import be.kdg.sillysealplatform.platform.port.out.LoadGamePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ListPlatformGamesQueryImpl implements ListPlatformGamesQuery {
    private final LoadGamePort loadGamePort;

    @Override
    public List<Game> list(FindPlatformGamesQuery query) {
        return loadGamePort.searchByTermAndTags(query.searchQuery(), query.tags());
    }
}
