package be.kdg.sillysealplatform.social.adapter.in.dto.response;

import java.util.UUID;

public record FriendRequestUserResponse(
        UUID id,
        String username,
        String email
) {
}
