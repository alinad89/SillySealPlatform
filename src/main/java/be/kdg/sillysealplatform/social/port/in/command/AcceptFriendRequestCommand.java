package be.kdg.sillysealplatform.social.port.in.command;

import java.util.UUID;

public record AcceptFriendRequestCommand(
        UUID friendRequestId,
        UUID receiverId
) {
}
