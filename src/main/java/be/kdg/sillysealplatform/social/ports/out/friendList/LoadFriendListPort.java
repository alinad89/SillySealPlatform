package be.kdg.sillysealplatform.social.ports.out.friendList;

import be.kdg.sillysealplatform.social.domain.FriendList;
import be.kdg.sillysealplatform.social.domain.ids.FriendListId;
import be.kdg.sillysealplatform.social.domain.ids.PlayerId;

import java.util.List;
import java.util.Optional;

public interface LoadFriendListPort {
    Optional<FriendList> findById(FriendListId id);
    Optional<FriendList> findByOwnerId(PlayerId ownerId);
    List<FriendList> findAll();
}
