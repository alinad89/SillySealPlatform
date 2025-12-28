package be.kdg.sillysealplatform.developer.adapter.out.jpa.entity.mappers;

import be.kdg.sillysealplatform.developer.adapter.out.jpa.entity.AdministratorJpaEntity;
import be.kdg.sillysealplatform.developer.domain.Administrator;
import be.kdg.sillysealplatform.developer.domain.value.id.AdministratorId;
import be.kdg.sillysealplatform.developer.domain.value.id.ExternalUserReference;

import java.util.UUID;

public record AdminJpaMapper (


){
    public static Administrator toDomain(AdministratorJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        return Administrator.rehydrate(
                AdministratorId.of(entity.getId()),
                entity.getEmail(),
                ExternalUserReference.of(entity.getSub())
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
