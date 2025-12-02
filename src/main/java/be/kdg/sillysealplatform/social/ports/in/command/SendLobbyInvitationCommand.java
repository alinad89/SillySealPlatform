package be.kdg.sillysealplatform.social.ports.in.command;

import java.util.UUID;

public record SendLobbyInvitationCommand(
        UUID senderId,
        UUID receiverId,
        UUID lobbyId
) {}