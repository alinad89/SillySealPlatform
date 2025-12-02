package be.kdg.sillysealplatform.social.adapters.in.dto.response;

import java.util.UUID;

public record FriendResponse(
        UUID id,
        String email,
        String username
) {
}
