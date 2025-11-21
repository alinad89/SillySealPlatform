package be.kdg.sillysealplatform.developer.domain.commands;

import java.util.UUID;

public record CreateDeveloperCommand(
        String name,
        String email
) {
}
