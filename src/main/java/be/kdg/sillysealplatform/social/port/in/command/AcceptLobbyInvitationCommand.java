package be.kdg.sillysealplatform.social.port.in.command;

import java.util.UUID;

public record AcceptLobbyInvitationCommand(
        UUID invitationId,
        String receiverExternalReference
) {}