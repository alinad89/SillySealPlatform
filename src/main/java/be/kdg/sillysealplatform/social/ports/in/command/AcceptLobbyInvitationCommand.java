package be.kdg.sillysealplatform.social.ports.in.command;

import java.util.UUID;

public record AcceptLobbyInvitationCommand(
        UUID invitationId,
        String receiverExternalReference
) {}