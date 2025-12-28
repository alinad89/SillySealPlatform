package be.kdg.sillysealplatform.social.domain.ids;

import java.util.UUID;

public record FriendRequestId(UUID value) {
    public FriendRequestId {
        if (value == null) throw new IllegalArgumentException("FriendRequestId cannot be null");
    }

    public static FriendRequestId generate() {
        return new FriendRequestId(UUID.randomUUID());
    }

    public static FriendRequestId of(UUID id) {
        return new FriendRequestId(id);
    }

}
