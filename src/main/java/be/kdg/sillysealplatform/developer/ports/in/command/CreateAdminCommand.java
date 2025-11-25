package be.kdg.sillysealplatform.developer.ports.in.command;

import be.kdg.sillysealplatform.developer.domain.AdministratorId;

public record CreateAdminCommand(
        AdministratorId id,
        String email,
        String sub
) {
}
