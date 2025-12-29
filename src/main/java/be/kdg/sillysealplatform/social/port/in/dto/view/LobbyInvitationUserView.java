package be.kdg.sillysealplatform.social.port.in.dto.view;

import java.util.UUID;

public record LobbyInvitationUserView(
        UUID id,
        String username,
        String email
) {}
