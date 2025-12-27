package be.kdg.sillysealplatform.social.port.in.view;

import java.util.UUID;

public record LobbyInvitationUserView(
        UUID id,
        String username,
        String email
) {}