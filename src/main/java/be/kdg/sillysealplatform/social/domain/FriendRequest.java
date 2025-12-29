package be.kdg.sillysealplatform.social.domain;


import be.kdg.sillysealplatform.social.domain.exception.FriendRequestException;
import be.kdg.sillysealplatform.social.domain.ids.FriendRequestId;
import be.kdg.sillysealplatform.social.domain.ids.PlayerId;

import java.time.Instant;

public class FriendRequest {
    private final FriendRequestId id;
    private final PlayerId sender;
    private final PlayerId receiver;
    private final Instant issuedAt;

    private boolean accepted;

    private FriendRequest(FriendRequestId id,
                          PlayerId sender,
                          PlayerId receiver,
                          Instant issuedAt) {
        if (sender.equals(receiver)) {
            throw new FriendRequestException("Cannot send a friend request to yourself.");
        }

        this.id = id;
        this.sender = sender;
        this.receiver = receiver;
        this.issuedAt = issuedAt;
        this.accepted = false;
    }

    public static FriendRequest issue(PlayerId sender, PlayerId receiver) {
        return new FriendRequest(
                FriendRequestId.generate(),
                sender,
                receiver,
                Instant.now()
        );
    }

    public static FriendRequest rehydrate(FriendRequestId id, PlayerId sender, PlayerId receiver,
                                          Instant issuedAt, boolean accepted) {
        FriendRequest friendRequest = new FriendRequest(id, sender, receiver, issuedAt);
        if (accepted) {
            friendRequest.accepted = true;
        }
        return friendRequest;
    }

    public void acceptBy(PlayerId receiverAttemptingToAccept) {
        if (!this.receiver.equals(receiverAttemptingToAccept)) {
            throw new FriendRequestException("Friend request does not belong to this receiver.");
        }
        if (accepted) {
            throw new FriendRequestException("Friend request is already accepted.");
        }
        this.accepted = true;
    }
    public void accept() {
        if (accepted) throw new FriendRequestException("Friend request is already accepted.");
        this.accepted = true;
    }

    // Getters
    public FriendRequestId id() { return id; }
    public PlayerId sender() { return sender; }
    public PlayerId receiver() { return receiver; }
    public boolean isAccepted() { return accepted; }
    public Instant issuedAt() { return issuedAt; }
}
