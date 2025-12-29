package be.kdg.sillysealplatform.social.port.in.dto.command;

import java.util.UUID;

public record SendLobbyInvitationCommand(
        String senderExternalReference,
        UUID receiverId,
        UUID lobbyId
) {}
