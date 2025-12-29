package be.kdg.sillysealplatform.social.core;

import be.kdg.sillysealplatform.social.domain.ExternalPlayerReference;
import be.kdg.sillysealplatform.social.domain.ids.FriendRequestId;
import be.kdg.sillysealplatform.social.port.in.usecase.DeclineFriendRequestUseCase;
import be.kdg.sillysealplatform.social.port.in.dto.command.FriendRequestDeclinedCommand;
import be.kdg.sillysealplatform.social.port.out.friendRequest.LoadFriendRequestPort;
import be.kdg.sillysealplatform.social.port.out.friendRequest.SaveFriendRequestPort;
import be.kdg.sillysealplatform.social.port.out.playerProjection.LoadPlayerProjectionPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class DeclineFriendRequestUseCaseImpl implements DeclineFriendRequestUseCase {

    private final LoadFriendRequestPort loadFriendRequestPort;
    private final SaveFriendRequestPort saveFriendRequestPort;
    private final LoadPlayerProjectionPort loadPlayerProjectionPort;

    @Override
    public void handle(FriendRequestDeclinedCommand cmd) {
        var externalRef = ExternalPlayerReference.of(cmd.sub());
        var receiverProjection = loadPlayerProjectionPort.findByExternalReference(externalRef)
                .orElseThrow(() -> new IllegalArgumentException("Player not found for subject ID: " + cmd.sub()));
        var receiverId = receiverProjection.id();

        var friendRequestId = FriendRequestId.of(cmd.friendRequestId());
        var friendRequest = loadFriendRequestPort.findById(friendRequestId)
                .orElseThrow(() -> new IllegalArgumentException("Friend request not found"));

        if (!friendRequest.receiver().equals(receiverId)) {
            throw new IllegalArgumentException("Friend request does not belong to this receiver.");
        }
        if (friendRequest.isAccepted()) {
            throw new IllegalArgumentException("Friend request is already accepted.");
        }

        friendRequest.acceptBy(receiverId);
        saveFriendRequestPort.save(friendRequest);
    }
}
