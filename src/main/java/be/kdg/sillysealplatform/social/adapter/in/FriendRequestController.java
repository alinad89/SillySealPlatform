package be.kdg.sillysealplatform.social.adapter.in;

import be.kdg.sillysealplatform.config.CustomPrincipal;
import be.kdg.sillysealplatform.social.adapter.in.dto.request.SendFriendRequestDto;
import be.kdg.sillysealplatform.social.adapter.in.dto.response.FriendRequestListItemResponse;
import be.kdg.sillysealplatform.social.adapter.in.dto.response.FriendRequestResponse;
import be.kdg.sillysealplatform.social.adapter.in.dto.response.FriendRequestUserResponse;
import be.kdg.sillysealplatform.social.domain.FriendRequest;
import be.kdg.sillysealplatform.social.domain.ids.PlayerId;
import be.kdg.sillysealplatform.social.port.in.dto.command.AcceptFriendRequestCommand;
import be.kdg.sillysealplatform.social.port.in.dto.command.FriendRequestCommand;
import be.kdg.sillysealplatform.social.port.in.dto.command.FriendRequestDeclinedCommand;
import be.kdg.sillysealplatform.social.port.in.dto.command.RemoveFriendCommand;
import be.kdg.sillysealplatform.social.port.in.query.ListIncomingFriendRequestsQuery;
import be.kdg.sillysealplatform.social.port.in.usecase.AcceptFriendRequestUseCase;
import be.kdg.sillysealplatform.social.port.in.usecase.DeclineFriendRequestUseCase;
import be.kdg.sillysealplatform.social.port.in.usecase.RemoveFriendUseCase;
import be.kdg.sillysealplatform.social.port.in.usecase.SendFriendRequestUseCase;
import be.kdg.sillysealplatform.social.port.out.playerProjection.LoadPlayerProjectionPort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/friend-requests")
@RequiredArgsConstructor
public class FriendRequestController {

    private final SendFriendRequestUseCase sendFriendRequestUseCase;
    private final AcceptFriendRequestUseCase acceptFriendRequestUseCase;
    private final ListIncomingFriendRequestsQuery listIncomingFriendRequestsQuery;
    private final LoadPlayerProjectionPort loadPlayerProjectionPort;
    private final DeclineFriendRequestUseCase declineFriendRequestUseCase;
    private final RemoveFriendUseCase removeFriendUseCase;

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
        // Convert Keycloak subject ID to platform player ID
        var externalRef = be.kdg.sillysealplatform.social.domain.ExternalPlayerReference.of(principal.subjectId());
        var receiverProjection = loadPlayerProjectionPort.findByExternalReference(externalRef)
                .orElseThrow(() -> new IllegalArgumentException("Player not found for subject ID: " + principal.subjectId()));

        UUID receiverId = receiverProjection.id().value();

        var command = new AcceptFriendRequestCommand(
                friendRequestId,
                receiverId
        );

        acceptFriendRequestUseCase.handle(command);

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/declined")
    public ResponseEntity<Void> decline(
            @AuthenticationPrincipal CustomPrincipal principal,
            @PathVariable("id") UUID friendRequestId
    ) {
        String sub = principal.subjectId();
        declineFriendRequestUseCase.handle(
                new FriendRequestDeclinedCommand(
                        sub,
                        friendRequestId
                )
        );
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/me")
    public ResponseEntity<List<FriendRequestListItemResponse>> listIncoming(
            @AuthenticationPrincipal CustomPrincipal principal
    ) {
        // Convert Keycloak subject ID to platform player ID
        var externalRef = be.kdg.sillysealplatform.social.domain.ExternalPlayerReference.of(principal.subjectId());
        var receiverProjection = loadPlayerProjectionPort.findByExternalReference(externalRef)
                .orElseThrow(() -> new IllegalArgumentException("Player not found for subject ID: " + principal.subjectId()));

        UUID receiverId = receiverProjection.id().value();

        var requests = listIncomingFriendRequestsQuery.listForReceiver(receiverId).stream()
                .map(this::toResponse)
                .toList();

        return ResponseEntity.ok(requests);
    }

    @DeleteMapping("{playerId}")
    public ResponseEntity<Void> removeFriend(
            @AuthenticationPrincipal CustomPrincipal principal,
            @PathVariable String playerId
    ){
        String sub = principal.subjectId();
        PlayerId playerToBeRemoved = PlayerId.of(UUID.fromString(playerId));
        removeFriendUseCase.handle(
                new RemoveFriendCommand(
                        sub,
                        playerToBeRemoved
                )
        );
        return ResponseEntity.status(204).build();
    }


    private FriendRequestListItemResponse toResponse(FriendRequest request) {
        var senderProjection = loadPlayerProjectionPort.findById(request.sender())
                .orElseThrow(() -> new IllegalArgumentException("Sender not found"));
        var receiverProjection = loadPlayerProjectionPort.findById(request.receiver())
                .orElseThrow(() -> new IllegalArgumentException("Receiver not found"));

        var sender = new FriendRequestUserResponse(
                senderProjection.id().value(),
                senderProjection.username(),
                senderProjection.email()
        );

        var receiver = new FriendRequestUserResponse(
                receiverProjection.id().value(),
                receiverProjection.username(),
                receiverProjection.email()
        );

        return new FriendRequestListItemResponse(
                request.id().value(),
                sender,
                receiver,
                request.issuedAt()
        );
    }
}
