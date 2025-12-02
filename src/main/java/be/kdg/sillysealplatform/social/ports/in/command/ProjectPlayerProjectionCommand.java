package be.kdg.sillysealplatform.social.ports.in.command;

import java.util.UUID;

public record ProjectPlayerProjectionCommand(
        UUID playerId,
        String externalReference,
        String username,
        String email
) {
}
