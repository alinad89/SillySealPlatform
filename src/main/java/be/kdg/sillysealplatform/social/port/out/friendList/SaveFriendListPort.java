package be.kdg.sillysealplatform.social.port.out.friendList;

import be.kdg.sillysealplatform.social.domain.FriendList;

public interface SaveFriendListPort {
    FriendList save(FriendList friendList);
}
