package be.kdg.sillysealplatform.social.adapters.in.dto.response;

import java.time.Instant;
import java.util.UUID;

public record FriendRequestResponse(
        UUID id,
        UUID senderId,
        UUID receiverId,
        boolean accepted,
        Instant issuedAt
) {
}
