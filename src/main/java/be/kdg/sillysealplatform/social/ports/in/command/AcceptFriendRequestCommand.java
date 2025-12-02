package be.kdg.sillysealplatform.social.ports.in.command;

import java.util.UUID;

public record AcceptFriendRequestCommand(
        UUID friendRequestId,
        UUID receiverId
) {
}
