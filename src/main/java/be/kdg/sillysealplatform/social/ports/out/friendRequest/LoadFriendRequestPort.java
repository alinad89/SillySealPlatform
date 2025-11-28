package be.kdg.sillysealplatform.social.ports.out.friendRequest;

import be.kdg.sillysealplatform.social.domain.FriendRequest;
import be.kdg.sillysealplatform.social.domain.ids.FriendRequestId;

import java.util.List;
import java.util.Optional;

public interface LoadFriendRequestPort {
    Optional<FriendRequest> findById(FriendRequestId id);
    List<FriendRequest> findAll();
}
