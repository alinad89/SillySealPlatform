package be.kdg.sillysealplatform.social.adapters.in;

import be.kdg.sillysealplatform.social.adapters.in.dto.request.SendFriendRequestDto;
import be.kdg.sillysealplatform.social.adapters.in.dto.response.FriendRequestResponse;
import be.kdg.sillysealplatform.social.ports.in.SendFriendRequestUseCase;
import be.kdg.sillysealplatform.social.ports.in.command.FriendRequestCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/friend-requests")
@RequiredArgsConstructor
public class FriendRequestController {

    private final SendFriendRequestUseCase sendFriendRequestUseCase;

    @PostMapping
    public ResponseEntity<FriendRequestResponse> sendFriendRequest(
            @RequestBody SendFriendRequestDto request
    ) {
        var command = new FriendRequestCommand(
                request.senderId(),
                request.receiverId()
        );

        var friendRequest = sendFriendRequestUseCase.handle(command);

        var response = new FriendRequestResponse(
                friendRequest.id().value(),
                friendRequest.sender().value(),
                friendRequest.receiver().value(),
                friendRequest.isAccepted(),
                friendRequest.issuedAt()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
