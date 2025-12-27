package be.kdg.sillysealplatform.social.port.in.command;

import java.util.UUID;

public record SendLobbyInvitationCommand(
        String senderExternalReference,
        UUID receiverId,
        UUID lobbyId
) {}