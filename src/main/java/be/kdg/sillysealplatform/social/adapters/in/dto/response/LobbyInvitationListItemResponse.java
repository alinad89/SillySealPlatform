package be.kdg.sillysealplatform.social.adapters.in.dto.response;

import java.time.Instant;
import java.util.UUID;

public record LobbyInvitationListItemResponse(
        UUID id,
        LobbyInvitationUserResponse sender,
        LobbyInvitationUserResponse receiver,
        UUID lobbyId,
        Instant issuedAt
) {}