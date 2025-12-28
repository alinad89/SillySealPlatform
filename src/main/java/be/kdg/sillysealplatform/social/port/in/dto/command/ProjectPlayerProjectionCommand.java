package be.kdg.sillysealplatform.social.port.in.dto.command;

import java.util.UUID;

public record ProjectPlayerProjectionCommand(
        UUID playerId,
        String externalReference,
        String username,
        String email
) {
}
