package be.kdg.sillysealplatform.social.adapters.in;

import be.kdg.sillysealplatform.config.CustomPrincipal;
import be.kdg.sillysealplatform.social.adapters.in.dto.request.SendLobbyInvitationDto;
import be.kdg.sillysealplatform.social.adapters.in.dto.response.LobbyInvitationResponse;
import be.kdg.sillysealplatform.social.domain.LobbyInvitation;
import be.kdg.sillysealplatform.social.ports.in.SendLobbyInvitationUseCase;
import be.kdg.sillysealplatform.social.ports.in.command.SendLobbyInvitationCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/lobby-invitations")
@RequiredArgsConstructor
public class LobbyInvitationController {

    private final SendLobbyInvitationUseCase sendLobbyInvitationUseCase;

    @PostMapping
    public ResponseEntity<LobbyInvitationResponse> createLobbyInvitation(
            @AuthenticationPrincipal CustomPrincipal principal,
            @RequestBody SendLobbyInvitationDto request
    ) {
        UUID senderId = UUID.fromString(principal.subjectId());

        var command = new SendLobbyInvitationCommand(
                senderId,
                request.receiver(),
                request.lobby()
        );

        LobbyInvitation invitation = sendLobbyInvitationUseCase.handle(command);

        var response = new LobbyInvitationResponse(invitation.getId().value());

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}
