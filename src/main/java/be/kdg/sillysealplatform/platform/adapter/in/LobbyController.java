package be.kdg.sillysealplatform.platform.adapter.in;

import be.kdg.sillysealplatform.config.CustomPrincipal;
import be.kdg.sillysealplatform.platform.adapter.in.request.ChangeLobbyModeRequest;
import be.kdg.sillysealplatform.platform.adapter.in.request.ChangeLobbyStatusRequest;
import be.kdg.sillysealplatform.platform.adapter.in.request.CreateLobbyRequest;
import be.kdg.sillysealplatform.platform.adapter.in.request.dto.LobbyStatusChangeAction;
import be.kdg.sillysealplatform.platform.adapter.in.response.MyLobbyResponse;
import be.kdg.sillysealplatform.platform.adapter.in.response.NewLobbyResponse;
import be.kdg.sillysealplatform.platform.adapter.in.response.ParticipantDto;
import be.kdg.sillysealplatform.platform.domain.lobby.Lobby;
import be.kdg.sillysealplatform.platform.domain.lobby.LobbyMembership;
import be.kdg.sillysealplatform.platform.domain.value.GameId;
import be.kdg.sillysealplatform.platform.port.in.*;
import be.kdg.sillysealplatform.platform.port.in.command.CreateLobbyCommand;
import be.kdg.sillysealplatform.platform.port.in.command.SetLobbyModeToPveCommand;
import be.kdg.sillysealplatform.platform.port.in.command.SetLobbyModeToPvpCommand;
import be.kdg.sillysealplatform.platform.port.in.command.StartGameCommand;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/lobbies")
@RequiredArgsConstructor
@Slf4j
public class LobbyController {
    private final CreateLobbyUseCase createLobbyUseCase;
    private final StartGameUseCase startGameUseCase;
    private final GetMyLobbyQuery getMyLobbyQuery;
    private final LeaveLobbyUseCase leaveLobbyUseCase;
    private final SetLobbyModeToPveUseCase setLobbyModeToPveUseCase;
    private final SetLobbyModeToPvpUseCase setLobbyModeToPvpUseCase;

    @PostMapping
    public ResponseEntity<NewLobbyResponse> createNewLobby(@AuthenticationPrincipal CustomPrincipal user,
                                                           @RequestBody CreateLobbyRequest request) {
        Lobby l = createLobbyUseCase.handle(new CreateLobbyCommand(
                user.subjectId(),
                new GameId(UUID.fromString(request.gameId())),
                request.aiType()
        ));
        return ResponseEntity.status(HttpStatus.CREATED).body(new NewLobbyResponse(l.getId().id().toString(),
                l.getKey().value()));
    }

    @GetMapping("/me")
    public ResponseEntity<MyLobbyResponse> getMyLobby(@AuthenticationPrincipal CustomPrincipal user) {
        var lobbyView = getMyLobbyQuery.getMyLobby(user.subjectId());

        if (lobbyView == null) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(MyLobbyResponse.fromView(lobbyView));
    }

    @DeleteMapping("/me")
    public ResponseEntity<Void> leaveLobby(@AuthenticationPrincipal CustomPrincipal user) {
        leaveLobbyUseCase.leaveLobby(user.subjectId());
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/me/status")
    public ResponseEntity<Void> changeLobbyStatus(@AuthenticationPrincipal CustomPrincipal user,
                                                  @RequestBody ChangeLobbyStatusRequest request) {
        if (request.action() == LobbyStatusChangeAction.START_GAME) {
            startGameUseCase.handle(new StartGameCommand(user.subjectId()));
        }
        return ResponseEntity.accepted().build();
    }

    @PatchMapping("/me/with-ai")
    public ResponseEntity<Void> changeGameMode(@AuthenticationPrincipal CustomPrincipal user,
                                               @RequestBody ChangeLobbyModeRequest request) {
        if (request.withAi()) {
            setLobbyModeToPveUseCase.handle(new SetLobbyModeToPveCommand(user.subjectId()));
        } else {
            setLobbyModeToPvpUseCase.handle(new SetLobbyModeToPvpCommand(user.subjectId()));
        }
        return ResponseEntity.noContent().build();
    }
}
