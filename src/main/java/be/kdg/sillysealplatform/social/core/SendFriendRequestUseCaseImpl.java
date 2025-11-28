package be.kdg.sillysealplatform.social.core;

import be.kdg.sillysealplatform.social.domain.FriendRequest;
import be.kdg.sillysealplatform.social.domain.ids.PlayerId;
import be.kdg.sillysealplatform.social.ports.in.SendFriendRequestUseCase;
import be.kdg.sillysealplatform.social.ports.in.command.FriendRequestCommand;
import be.kdg.sillysealplatform.social.ports.out.friendRequest.SaveFriendRequestPort;
import be.kdg.sillysealplatform.social.ports.out.playerProjection.LoadPlayerProjectionPort;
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
        var sender = PlayerId.of(cmd.sender());
        var receiver = PlayerId.of(cmd.receiver());

        var senderProjection = loadPlayerProjectionPort.findById(sender)
                .orElseThrow(() -> new IllegalArgumentException("Sender not found"));
        var receiverProjection = loadPlayerProjectionPort.findById(receiver)
                .orElseThrow(() -> new IllegalArgumentException("Receiver not found"));

        var friendRequest = FriendRequest.issue(sender, receiver);
        return saveFriendRequestPort.save(friendRequest);
    }
}
