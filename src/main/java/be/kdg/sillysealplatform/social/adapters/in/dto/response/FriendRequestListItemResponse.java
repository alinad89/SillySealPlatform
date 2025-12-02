package be.kdg.sillysealplatform.social.adapters.in.dto.response;

import java.time.Instant;
import java.util.UUID;

public record FriendRequestListItemResponse(
        UUID id,
        FriendRequestUserResponse sender,
        FriendRequestUserResponse receiver,
        Instant issuedAt
) {
}
