package be.kdg.sillysealplatform.platform.adapter.in;

import be.kdg.sillysealplatform.config.CustomPrincipal;
import be.kdg.sillysealplatform.platform.adapter.in.request.AddGameToGameLibraryRequest;
import be.kdg.sillysealplatform.platform.adapter.in.request.ChangeFavouriteStatusRequest;
import be.kdg.sillysealplatform.platform.domain.value.GameId;
import be.kdg.sillysealplatform.platform.port.in.AddGameToGameLibraryUseCase;
import be.kdg.sillysealplatform.platform.port.in.command.AddGameToGameLibraryCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/game-libraries")
public class GameLibraryController {

    private final AddGameToGameLibraryUseCase addGameToGameLibraryUseCase;

    @PatchMapping("/me/games")
    public ResponseEntity<Void> addGame(@AuthenticationPrincipal CustomPrincipal principal,
                                        @RequestBody AddGameToGameLibraryRequest request) {
        addGameToGameLibraryUseCase.handle(new AddGameToGameLibraryCommand(new GameId(UUID.fromString(request.gameId())),
                principal.subjectId()));
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/me/games/{gameId}")
    public ResponseEntity<Void> changeFavouriteStatus(@AuthenticationPrincipal CustomPrincipal principal,
                                                   @PathVariable UUID gameId,
                                                   @RequestBody ChangeFavouriteStatusRequest request) {

    }
}
