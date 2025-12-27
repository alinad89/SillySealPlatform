package be.kdg.sillysealplatform.social.port.in.command;

import java.util.UUID;

public record FriendRequestCommand(
        UUID sender,
        UUID receiver
) {
}
