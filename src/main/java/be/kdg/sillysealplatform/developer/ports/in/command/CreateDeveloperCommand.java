package be.kdg.sillysealplatform.developer.ports.in.command;

import be.kdg.sillysealplatform.developer.domain.DeveloperId;

public record CreateDeveloperCommand(
        DeveloperId id,
        String name,
        String email
) {
}
