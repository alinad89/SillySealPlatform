package be.kdg.sillysealplatform.social.domain.ids;

import java.util.UUID;

public record FriendListId(UUID value) {
    public FriendListId {
        if (value == null) throw new IllegalArgumentException("FriendListId cannot be null");
    }

    public static FriendListId generate() {
        return new FriendListId(UUID.randomUUID());
    }

    public static FriendListId of(UUID id) {
        return new FriendListId(id);
    }

}
