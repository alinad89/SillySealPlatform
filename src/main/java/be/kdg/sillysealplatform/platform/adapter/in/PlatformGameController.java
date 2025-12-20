package be.kdg.sillysealplatform.platform.adapter.in;

import be.kdg.sillysealplatform.platform.port.in.query.FindPlatformGameQuery;
import be.kdg.sillysealplatform.platform.port.in.query.FindPlatformGamesQuery;
import lombok.RequiredArgsConstructor;
import be.kdg.sillysealplatform.platform.adapter.in.response.PlatformGameDetailsResponse;
import be.kdg.sillysealplatform.platform.adapter.in.response.PlatformGameListItemResponse;
import be.kdg.sillysealplatform.platform.domain.enums.GameTags;
import be.kdg.sillysealplatform.platform.domain.value.GameId;
import be.kdg.sillysealplatform.platform.port.in.GetPlatformGameQuery;
import be.kdg.sillysealplatform.platform.port.in.ListPlatformGamesQuery;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/platform/games")
@RequiredArgsConstructor
public class PlatformGameController {

    private final ListPlatformGamesQuery listPlatformGamesQuery;
    private final GetPlatformGameQuery getPlatformGameQuery;

    @GetMapping
    public ResponseEntity<List<PlatformGameListItemResponse>> listGames(
            @RequestParam(value = "searchQuery", required = false) String searchQuery,
            @RequestParam(value = "filterBy", required = false) List<GameTags> filterBy
    ) {
        var games = listPlatformGamesQuery.list(new FindPlatformGamesQuery(searchQuery, filterBy));
        log.debug("Found {} platform games", games.size());
        log.debug("Games: {}", games);
        var response = games.stream()
                .map(PlatformGameListItemResponse::fromDomain)
                .toList();

        if (response.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlatformGameDetailsResponse> getGameById(
            @PathVariable("id") String id
    ) {
        GameId gameId = new GameId(UUID.fromString(id));
        var game = getPlatformGameQuery.get(new FindPlatformGameQuery(gameId));

        return ResponseEntity.ok(PlatformGameDetailsResponse.fromDomain(game));
    }
}
