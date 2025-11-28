package be.kdg.sillysealplatform.social.ports.out.friendRequest;

import be.kdg.sillysealplatform.social.domain.FriendRequest;

public interface SaveFriendRequestPort {
    FriendRequest save(FriendRequest friendRequest);
}
