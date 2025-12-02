package be.kdg.sillysealplatform.social.adapters.in;

import be.kdg.sillysealplatform.config.CustomPrincipal;
import be.kdg.sillysealplatform.social.adapters.in.dto.request.SendFriendRequestDto;
import be.kdg.sillysealplatform.social.adapters.in.dto.response.FriendRequestResponse;
import be.kdg.sillysealplatform.social.ports.in.AcceptFriendRequestUseCase;
import be.kdg.sillysealplatform.social.ports.in.SendFriendRequestUseCase;
import be.kdg.sillysealplatform.social.ports.in.command.AcceptFriendRequestCommand;
import be.kdg.sillysealplatform.social.ports.in.command.FriendRequestCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/friend-requests")
@RequiredArgsConstructor
public class FriendRequestController {

    private final SendFriendRequestUseCase sendFriendRequestUseCase;
    private final AcceptFriendRequestUseCase acceptFriendRequestUseCase;

    @PostMapping
    public ResponseEntity<FriendRequestResponse> sendFriendRequest(
            @AuthenticationPrincipal CustomPrincipal principal,
            @RequestBody SendFriendRequestDto request
    ) {
        UUID senderId = (UUID.fromString(principal.subjectId()));

        var command = new FriendRequestCommand(
                senderId,
                request.receiverId()
        );

        var friendRequest = sendFriendRequestUseCase.handle(command);

        var response = new FriendRequestResponse(
                friendRequest.id().value()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PatchMapping("/{id}/accepted")
    public ResponseEntity<Void> acceptFriendRequest(
            @AuthenticationPrincipal CustomPrincipal principal,
            @PathVariable("id") UUID friendRequestId
    ) {
        UUID receiverId = UUID.fromString(principal.subjectId());

        var command = new AcceptFriendRequestCommand(
                friendRequestId,
                receiverId
        );

        acceptFriendRequestUseCase.handle(command);

        return ResponseEntity.noContent().build();
    }
}
