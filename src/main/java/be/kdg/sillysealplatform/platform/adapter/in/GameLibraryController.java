package be.kdg.sillysealplatform.platform.adapter.in;

import be.kdg.sillysealplatform.config.CustomPrincipal;
import be.kdg.sillysealplatform.platform.adapter.in.request.AddGameToGameLibraryRequest;
import be.kdg.sillysealplatform.platform.adapter.in.request.ChangeFavouriteStatusRequest;
import be.kdg.sillysealplatform.platform.adapter.in.response.GameLibraryResponse;
import be.kdg.sillysealplatform.platform.domain.value.GameId;
import be.kdg.sillysealplatform.platform.port.in.query.GameLibraryQuery;
import be.kdg.sillysealplatform.platform.port.in.usecase.AddGameToFavouriteUseCase;
import be.kdg.sillysealplatform.platform.port.in.usecase.AddGameToGameLibraryUseCase;
import be.kdg.sillysealplatform.platform.port.in.usecase.RemoveGameFromFavouriteUseCase;
import be.kdg.sillysealplatform.platform.port.in.dto.command.AddGameToFavouriteCommand;
import be.kdg.sillysealplatform.platform.port.in.dto.command.AddGameToGameLibraryCommand;
import be.kdg.sillysealplatform.platform.port.in.dto.command.RemoveGameFromFavouriteCommand;
import be.kdg.sillysealplatform.platform.port.in.dto.querydto.QueryGameLibraryForUser;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/game-libraries")
public class GameLibraryController {

    private final AddGameToGameLibraryUseCase addGameToGameLibraryUseCase;
    private final AddGameToFavouriteUseCase addGameToFavouriteUseCase;
    private final RemoveGameFromFavouriteUseCase removeGameFromFavouriteUseCase;
    private final GameLibraryQuery gameLibraryQuery;

    @GetMapping("/me")
    public ResponseEntity<List<GameLibraryResponse>> loadMyLibrary(@AuthenticationPrincipal CustomPrincipal customPrincipal) {
        var fetchedGameLibrary = gameLibraryQuery.query(new QueryGameLibraryForUser(customPrincipal.subjectId()));
        var listOfGameLibraryResponse = fetchedGameLibrary.getGames().stream().map(GameLibraryResponse::from).toList();
        return ResponseEntity.ok(listOfGameLibraryResponse);
    }

    @PatchMapping("/me/games")
    public ResponseEntity<Void> addGame(@AuthenticationPrincipal CustomPrincipal principal,
                                        @RequestBody AddGameToGameLibraryRequest request) {
        addGameToGameLibraryUseCase.handle(new AddGameToGameLibraryCommand(GameId.of(UUID.fromString(request.gameId())),
                principal.subjectId()));
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/me/games/{gameId}")
    public ResponseEntity<Void> changeFavouriteStatus(@AuthenticationPrincipal CustomPrincipal principal,
                                                   @PathVariable String gameId,
                                                   @RequestBody ChangeFavouriteStatusRequest request) {
        switch (request.action()) {
            case MARK_AS_FAVOURITE -> addGameToFavouriteUseCase.handle(new AddGameToFavouriteCommand(
                    GameId.of(UUID.fromString(gameId)),principal.subjectId()));
            case REMOVE_FROM_FAVOURITE -> removeGameFromFavouriteUseCase.handle(new RemoveGameFromFavouriteCommand(
                    GameId.of(UUID.fromString(gameId)),principal.subjectId()
            ));
        }
        return ResponseEntity.noContent().build();
    }
}
