package be.kdg.sillysealplatform.developer.port.in.command;

import be.kdg.sillysealplatform.developer.domain.value.id.ExternalUserReference;

public record CreateDeveloperCommand(
        ExternalUserReference externalReference,
        String name,
        String email
) {
}
