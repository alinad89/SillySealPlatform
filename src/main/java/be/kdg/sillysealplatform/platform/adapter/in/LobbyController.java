package be.kdg.sillysealplatform.platform.adapter.in;

import be.kdg.sillysealplatform.config.CustomPrincipal;
import be.kdg.sillysealplatform.platform.adapter.in.request.ChangeLobbyStatusRequest;
import be.kdg.sillysealplatform.platform.adapter.in.request.CreateLobbyRequest;
import be.kdg.sillysealplatform.platform.adapter.in.response.NewLobbyResponse;
import be.kdg.sillysealplatform.platform.domain.Lobby;
import be.kdg.sillysealplatform.platform.domain.value.GameId;
import be.kdg.sillysealplatform.platform.port.in.CreateLobbyUseCase;
import be.kdg.sillysealplatform.platform.port.in.command.CreateLobbyCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/lobbies")
@RequiredArgsConstructor
public class LobbyController {
    private final CreateLobbyUseCase createLobbyUseCase;
    private final StartGameUseCase startGameUseCase;

    @PostMapping
    public ResponseEntity<NewLobbyResponse> createNewLobby(@AuthenticationPrincipal CustomPrincipal user,
                                                           @RequestBody CreateLobbyRequest request) {
        Lobby l =createLobbyUseCase.handle(new CreateLobbyCommand(user.subjectId(), new GameId(UUID.fromString(request.gameId()))));
        return ResponseEntity.status(HttpStatus.CREATED).body(new NewLobbyResponse(l.getId().id().toString(),
                l.getKey().value()));
    }

    @PatchMapping("/me/status")
    public ResponseEntity<Void> changeLobbyStatus(@AuthenticationPrincipal CustomPrincipal user,
                                                  @RequestBody ChangeLobbyStatusRequest request) {

    }
}
