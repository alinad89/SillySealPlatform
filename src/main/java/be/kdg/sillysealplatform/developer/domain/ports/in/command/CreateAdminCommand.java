package be.kdg.sillysealplatform.developer.domain.ports.in.command;

import be.kdg.sillysealplatform.developer.domain.AdministratorId;

public record CreateAdminCommand(
        AdministratorId id,
        String email,
        String sub
) {
}
