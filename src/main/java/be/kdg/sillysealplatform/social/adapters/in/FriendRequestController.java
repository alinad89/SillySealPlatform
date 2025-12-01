package be.kdg.sillysealplatform.social.adapters.in;

import be.kdg.sillysealplatform.config.CustomPrincipal;
import be.kdg.sillysealplatform.developer.domain.DeveloperId;
import be.kdg.sillysealplatform.social.adapters.in.dto.request.SendFriendRequestDto;
import be.kdg.sillysealplatform.social.adapters.in.dto.response.FriendRequestResponse;
import be.kdg.sillysealplatform.social.domain.ids.PlayerId;
import be.kdg.sillysealplatform.social.ports.in.SendFriendRequestUseCase;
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
}
