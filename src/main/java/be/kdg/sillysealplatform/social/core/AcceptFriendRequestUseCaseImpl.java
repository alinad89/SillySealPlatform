package be.kdg.sillysealplatform.social.core;

import be.kdg.sillysealplatform.social.domain.FriendList;
import be.kdg.sillysealplatform.social.domain.ids.FriendRequestId;
import be.kdg.sillysealplatform.social.domain.ids.PlayerId;
import be.kdg.sillysealplatform.social.port.in.usecase.AcceptFriendRequestUseCase;
import be.kdg.sillysealplatform.social.port.in.dto.command.AcceptFriendRequestCommand;
import be.kdg.sillysealplatform.social.port.out.friendList.LoadFriendListPort;
import be.kdg.sillysealplatform.social.port.out.friendList.SaveFriendListPort;
import be.kdg.sillysealplatform.social.port.out.friendRequest.LoadFriendRequestPort;
import be.kdg.sillysealplatform.social.port.out.friendRequest.SaveFriendRequestPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class AcceptFriendRequestUseCaseImpl implements AcceptFriendRequestUseCase {

    private final LoadFriendRequestPort loadFriendRequestPort;
    private final SaveFriendRequestPort saveFriendRequestPort;
    private final LoadFriendListPort loadFriendListPort;
    private final SaveFriendListPort saveFriendListPort;

    @Override
    public void handle(AcceptFriendRequestCommand command) {
        var receiverId = PlayerId.of(command.receiverId());
        var friendRequestId = FriendRequestId.of(command.friendRequestId());

        var friendRequest = loadFriendRequestPort.findById(friendRequestId)
                .orElseThrow(() -> new IllegalArgumentException("Friend request not found"));

        friendRequest.acceptBy(receiverId);
        saveFriendRequestPort.save(friendRequest);

        var receiverFriendList = loadFriendListPort.findByOwnerId(receiverId)
                .orElseGet(() -> FriendList.create(receiverId));
        receiverFriendList.addFriend(friendRequest.sender());
        saveFriendListPort.save(receiverFriendList);

        var senderFriendList = loadFriendListPort.findByOwnerId(friendRequest.sender())
                .orElseGet(() -> FriendList.create(friendRequest.sender()));
        senderFriendList.addFriend(receiverId);
        saveFriendListPort.save(senderFriendList);
    }
}
