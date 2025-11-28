package be.kdg.sillysealplatform.social.adapters.in.dto.request;

import java.util.UUID;

public record SendFriendRequestDto(
        UUID senderId,
        UUID receiverId
) {
}
