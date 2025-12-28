package be.kdg.sillysealplatform.platform.adapter.in;

import be.kdg.sillysealplatform.platform.port.in.dto.querydto.FindPlatformGameQuery;
import be.kdg.sillysealplatform.platform.port.in.dto.querydto.FindPlatformGamesQuery;
import lombok.RequiredArgsConstructor;
import be.kdg.sillysealplatform.platform.adapter.in.response.PlatformGameDetailsResponse;
import be.kdg.sillysealplatform.config.CustomPrincipal;
import be.kdg.sillysealplatform.platform.adapter.in.response.PlatformGameListItemResponse;
import be.kdg.sillysealplatform.platform.adapter.in.response.PlatformGameListItemWithOwnershipResponse;
import be.kdg.sillysealplatform.platform.domain.enums.GameTags;
import be.kdg.sillysealplatform.platform.domain.value.GameId;
import be.kdg.sillysealplatform.platform.port.in.query.GetPlatformGameQuery;
import be.kdg.sillysealplatform.platform.port.in.query.ListPlatformGamesQuery;
import be.kdg.sillysealplatform.platform.port.in.query.ListPlatformGamesWithOwnershipQuery;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.annotation.AuthenticationPrincipal;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import be.kdg.sillysealplatform.platform.port.in.dto.querydto.FindPlatformGamesWithOwnershipQuery;

@Slf4j
@RestController
@RequestMapping("/api/platform/games")
@RequiredArgsConstructor
public class PlatformGameController {

    private final ListPlatformGamesQuery listPlatformGamesQuery;
    private final ListPlatformGamesWithOwnershipQuery listPlatformGamesWithOwnershipQuery;
    private final GetPlatformGameQuery getPlatformGameQuery;

    @GetMapping
    public ResponseEntity<List<? extends PlatformGameListItemResponse>> listGames(
            @AuthenticationPrincipal CustomPrincipal principal,
            @RequestParam(value = "searchQuery", required = false) String searchQuery,
            @RequestParam(value = "filterBy", required = false) List<GameTags> filterBy
    ) {
        var response = principal == null
                ? listPlatformGamesQuery.list(new FindPlatformGamesQuery(searchQuery, filterBy))
                        .stream()
                        .map(PlatformGameListItemResponse::fromDomain)
                        .toList()
                : listPlatformGamesWithOwnershipQuery
                        .list(new FindPlatformGamesWithOwnershipQuery(principal.subjectId(), searchQuery, filterBy))
                        .stream()
                        .map(gameWithOwnership ->
                                PlatformGameListItemWithOwnershipResponse.fromDomain(
                                        gameWithOwnership.game(),
                                        gameWithOwnership.owned()
                                )
                        )
                        .toList();

        log.debug("Found {} platform games", response.size());

        if (response.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlatformGameDetailsResponse> getGameById(
            @PathVariable("id") String id
    ) {
        GameId gameId = GameId.of(UUID.fromString(id));
        var game = getPlatformGameQuery.get(new FindPlatformGameQuery(gameId));

        return ResponseEntity.ok(PlatformGameDetailsResponse.fromDomain(game));
    }
}
