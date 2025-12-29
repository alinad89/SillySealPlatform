package be.kdg.sillysealplatform.social.domain;

import be.kdg.sillysealplatform.social.domain.exception.FriendListException;
import be.kdg.sillysealplatform.social.domain.ids.FriendListId;
import be.kdg.sillysealplatform.social.domain.ids.PlayerId;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class FriendList {

    private final FriendListId id;
    private final PlayerId owner;

    private final Set<PlayerId> friends = new HashSet<>();

    private FriendList(FriendListId id, PlayerId owner) {
        this.id = id;
        this.owner = owner;
    }

    public static FriendList create(PlayerId owner) {
        return new FriendList(FriendListId.generate(), owner);
    }

    public static FriendList rehydrate(FriendListId id, PlayerId owner, Set<PlayerId> friends) {
        FriendList friendList = new FriendList(id, owner);
        friendList.friends.addAll(friends);
        return friendList;
    }

    public void addFriend(PlayerId friend) {
        if (friend.equals(owner)) {
            throw new FriendListException("Cannot add yourself as a friend.");
        }

        friends.add(friend);
    }

    public void removeFriend(PlayerId friend) {
        friends.remove(friend);
    }

    public Set<PlayerId> getFriends() {
        return Collections.unmodifiableSet(friends);
    }

    public FriendListId id() { return id; }
    public PlayerId owner() { return owner; }
}
