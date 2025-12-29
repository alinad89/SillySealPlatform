package be.kdg.sillysealplatform.developer.domain.value.id;

import java.util.UUID;

public record AdministratorId(
        UUID id
) {
    public static AdministratorId generate() {
        return new AdministratorId(UUID.randomUUID());
    }

    public static AdministratorId of(UUID id) {
        return new AdministratorId(id);
    }
}
