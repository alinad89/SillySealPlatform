package be.kdg.sillysealplatform.social.adapters.in.dto.request;

import java.util.UUID;

public record SendLobbyInvitationDto(
        UUID lobby,
        UUID receiver
) {}