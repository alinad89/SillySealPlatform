package be.kdg.sillysealplatform.social.adapters.in.dto.response;

import java.util.UUID;

public record LobbyInvitationUserResponse(
        UUID id,
        String username,
        String email
) {}