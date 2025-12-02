package be.kdg.sillysealplatform.social.ports.in.view;

import java.time.Instant;
import java.util.UUID;

public record LobbyInvitationView(
        UUID id,
        LobbyInvitationUserView sender,
        LobbyInvitationUserView receiver,
        UUID lobbyId,
        Instant issuedAt
) {}