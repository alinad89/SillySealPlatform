package be.kdg.sillysealplatform.developer.adapter.out.jpa.entity.mappers;

import be.kdg.sillysealplatform.developer.adapter.out.jpa.entity.DeveloperJpaEntity;
import be.kdg.sillysealplatform.developer.domain.Developer;
import be.kdg.sillysealplatform.developer.domain.value.DeveloperApiKey;
import be.kdg.sillysealplatform.developer.domain.value.id.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.value.id.ExternalUserReference;

public class DeveloperJpaMapper {

    private DeveloperJpaMapper() {
    }

    /* ---------- JPA → Domain ---------- */
    public static Developer fromJpa(DeveloperJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        return Developer.rehydrate(
                DeveloperId.of(entity.getId()),
                entity.getName(),
                entity.getEmail(),
                entity.getApiKey() != null ? new DeveloperApiKey(entity.getApiKey()) : null,
                ExternalUserReference.of(entity.getExternalReference())
        );
    }

    /* ---------- Domain → JPA ---------- */
    public static DeveloperJpaEntity toJpa(Developer developer) {
        if (developer == null) {
            return null;
        }

        var developerId = developer.getId() != null ? developer.getId().id() : null;


        var apiKey = developer.getCurrentApiKey() != null ? developer.getCurrentApiKey().key() : null;

        return new DeveloperJpaEntity(
                developerId,
                developer.getName(),
                developer.getEmail(),
                developer.getReference().sub(),
                apiKey
        );
    }
}
