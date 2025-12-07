package be.kdg.sillysealplatform.platform.adapter.in;

import be.kdg.sillysealplatform.config.CustomPrincipal;
import be.kdg.sillysealplatform.platform.adapter.in.request.ChangeLobbyStatusRequest;
import be.kdg.sillysealplatform.platform.adapter.in.request.CreateLobbyRequest;
import be.kdg.sillysealplatform.platform.adapter.in.request.dto.LobbyStatusChangeAction;
import be.kdg.sillysealplatform.platform.adapter.in.response.LobbyResponse;
import be.kdg.sillysealplatform.platform.adapter.in.response.NewLobbyResponse;
import be.kdg.sillysealplatform.platform.adapter.in.response.ParticipantDto;
import be.kdg.sillysealplatform.platform.domain.lobby.Lobby;
import be.kdg.sillysealplatform.platform.domain.lobby.LobbyMembership;
import be.kdg.sillysealplatform.platform.domain.value.GameId;
import be.kdg.sillysealplatform.platform.port.in.CreateLobbyUseCase;
import be.kdg.sillysealplatform.platform.port.in.GetMyLobbyQuery;
import be.kdg.sillysealplatform.platform.port.in.LeaveLobbyUseCase;
import be.kdg.sillysealplatform.platform.port.in.StartGameUseCase;
import be.kdg.sillysealplatform.platform.port.in.command.CreateLobbyCommand;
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

    @PostMapping
    public ResponseEntity<NewLobbyResponse> createNewLobby(@AuthenticationPrincipal CustomPrincipal user,
                                                           @RequestBody CreateLobbyRequest request) {
        Lobby l =createLobbyUseCase.handle(new CreateLobbyCommand(user.subjectId(), new GameId(UUID.fromString(request.gameId()))));
        return ResponseEntity.status(HttpStatus.CREATED).body(new NewLobbyResponse(l.getId().id().toString(),
                l.getKey().value()));
    }

    @GetMapping("/me")
    public ResponseEntity<LobbyResponse> getMyLobby(@AuthenticationPrincipal CustomPrincipal user) {
        var lobbyOptional = getMyLobbyQuery.getMyLobby(user.subjectId());

        if (lobbyOptional.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        var membership = lobbyOptional.get();
        var lobby = membership.getLobby();

        log.info("GET /api/lobbies/me - User: {}", user.subjectId());
        log.info("Membership ID: {}", membership.getId().id());
        log.info("Membership owner: {}", membership.getMember().getId().id());
        log.info("Other participants count: {}", membership.getOtherParticipants().size());
        log.info("Other participants: {}", membership.getOtherParticipants().stream()
                .map(p -> p.getId().id().toString() + " (" + p.getUsername() + ")")
                .toList());

        // Map other participants to DTOs
        var otherParticipantDtos = membership.getOtherParticipants().stream()
                .map(player -> new ParticipantDto(
                        player.getId().id().toString(),
                        player.getUsername(),
                        player.getEmail()
                ))
                .toList();

        // Get the isOwner flag from the membership
        boolean isOwner = membership.isOwner();

        // Get all player IDs (owner + other participants)
        var playerIds = new java.util.ArrayList<String>();
        playerIds.add(membership.getMember().getId().id().toString());
        membership.getOtherParticipants().stream()
                .map(player -> player.getId().id().toString())
                .forEach(playerIds::add);

        // Get game session link (may be empty if game hasn't started)
        String gameSessionLink = membership.getLink() != null && !membership.getLink().isEmpty()
                ? membership.getLink()
                : null;

        var response = new LobbyResponse(
                lobby.getId().id().toString(),
                lobby.getKey().value(),
                lobby.getGame().id().id().toString(),
                lobby.getGame().name(),
                lobby.getStatus().toString(),
                otherParticipantDtos,
                isOwner,
                gameSessionLink,
                playerIds
        );

        return ResponseEntity.ok(response);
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
}
