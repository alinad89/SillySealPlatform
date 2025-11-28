package be.kdg.sillysealplatform.social.ports.in.command;

import java.util.UUID;

public record FriendRequestCommand(
        UUID sender,
        UUID receiver
) {
}
