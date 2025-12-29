package be.kdg.sillysealplatform.social.core;

import be.kdg.sillysealplatform.social.domain.ExternalPlayerReference;
import be.kdg.sillysealplatform.social.domain.FriendRequest;
import be.kdg.sillysealplatform.social.domain.ids.PlayerId;
import be.kdg.sillysealplatform.social.port.in.usecase.SendFriendRequestUseCase;
import be.kdg.sillysealplatform.social.port.in.dto.command.FriendRequestCommand;
import be.kdg.sillysealplatform.social.port.out.friendRequest.SaveFriendRequestPort;
import be.kdg.sillysealplatform.social.port.out.playerProjection.LoadPlayerProjectionPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class SendFriendRequestUseCaseImpl implements SendFriendRequestUseCase {

    private final SaveFriendRequestPort saveFriendRequestPort;
    private final LoadPlayerProjectionPort loadPlayerProjectionPort;

    @Override
    public FriendRequest handle(FriendRequestCommand cmd) {
        // cmd.sender() is Keycloak subject ID (external reference) from JWT token
        // cmd.receiver() is Platform player ID from frontend search results
        var senderExternalRef = ExternalPlayerReference.of(cmd.sender().toString());
        var receiverId = PlayerId.of(cmd.receiver());

        var senderProjection = loadPlayerProjectionPort.findByExternalReference(senderExternalRef)
                .orElseThrow(() -> new IllegalArgumentException("Sender not found"));
        var receiverProjection = loadPlayerProjectionPort.findById(receiverId)
                .orElseThrow(() -> new IllegalArgumentException("Receiver not found"));

        var friendRequest = FriendRequest.issue(senderProjection.id(), receiverProjection.id());
        return saveFriendRequestPort.save(friendRequest);
    }
}
