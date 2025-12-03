package be.kdg.sillysealplatform.social.ports.in.view;

import java.util.UUID;

public record LobbyInvitationUserView(
        UUID id,
        String username,
        String email
) {}