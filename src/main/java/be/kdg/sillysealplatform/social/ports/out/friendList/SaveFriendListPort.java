package be.kdg.sillysealplatform.social.ports.out.friendList;

import be.kdg.sillysealplatform.social.domain.FriendList;

public interface SaveFriendListPort {
    FriendList save(FriendList friendList);
}
