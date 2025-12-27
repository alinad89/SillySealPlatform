package be.kdg.sillysealplatform.social.port.in.command;

import java.util.UUID;

public record FriendRequestDeclinedCommand(
        String sub,
        UUID friendRequestId
) {
}
