package be.kdg.sillysealplatform.platform.port.in.dto.command;

import java.util.UUID;

public record ProjectLobbyInvitationAcceptedCommand(
        UUID invitationId,
        UUID senderId,
        UUID receiverId,
        UUID lobbyId
) {
}
