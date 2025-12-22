package be.kdg.sillysealplatform.social.ports.in.command;

import java.util.UUID;

public record FriendRequestDeclinedCommand(
        String sub,
        UUID friendRequestId
) {
}
