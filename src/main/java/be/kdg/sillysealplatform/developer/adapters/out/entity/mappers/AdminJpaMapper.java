package be.kdg.sillysealplatform.developer.adapters.out.entity.mappers;

import be.kdg.sillysealplatform.developer.adapters.out.entity.AdministratorJpaEntity;
import be.kdg.sillysealplatform.developer.domain.Administrator;
import be.kdg.sillysealplatform.developer.domain.AdministratorId;

import java.util.UUID;

public record AdminJpaMapper (


){
    public static Administrator toDomain(AdministratorJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        return Administrator.rehydrate(
                new AdministratorId(entity.getId()),
                entity.getEmail(),
                entity.getSub()
        );
    }

    /* ---------- Domain → JPA ---------- */
    public static AdministratorJpaEntity toJpa(Administrator admin) {
        if (admin == null) {
            return null;
        }

        UUID adminId = admin.getId() != null
                ? admin.getId().id()
                : null;

        return new AdministratorJpaEntity(
                adminId,
                admin.getEmail(),
                admin.getSub()
        );
    }
}
