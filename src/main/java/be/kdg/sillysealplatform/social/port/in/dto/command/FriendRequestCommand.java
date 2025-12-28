package be.kdg.sillysealplatform.social.port.in.dto.command;

import java.util.UUID;

public record FriendRequestCommand(
        UUID sender,
        UUID receiver
) {
}
