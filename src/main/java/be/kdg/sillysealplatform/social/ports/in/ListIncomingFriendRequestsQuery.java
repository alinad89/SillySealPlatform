package be.kdg.sillysealplatform.social.ports.in;

import be.kdg.sillysealplatform.social.domain.FriendRequest;

import java.util.List;
import java.util.UUID;

public interface ListIncomingFriendRequestsQuery {
    List<FriendRequest> listForReceiver(UUID receiverId);
}
