package be.kdg.sillysealplatform.developer.port.in.command;

import be.kdg.sillysealplatform.developer.domain.value.id.AdministratorId;

public record CreateAdminCommand(
        AdministratorId id,
        String email,
        String sub
) {
}
