package be.kdg.sillysealplatform.developer.adapters.out.entity.mappers;

import be.kdg.sillysealplatform.developer.adapters.out.entity.DeveloperJpaEntity;
import be.kdg.sillysealplatform.developer.domain.Developer;
import be.kdg.sillysealplatform.developer.domain.DeveloperId;

import java.util.ArrayList;

public class DeveloperJpaMapper {

    private DeveloperJpaMapper() {
    }


    /* ---------- JPA → Domain ---------- */
    public static Developer fromJpa(DeveloperJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        return Developer.rehydrate(
                new DeveloperId(entity.getId()),
                entity.getName(),
                entity.getEmail(),
                new ArrayList<>() // TODO: map games later
        );
    }


    /* ---------- Domain → JPA ---------- */
    public static DeveloperJpaEntity toJpa(Developer developer) {
        if (developer == null) {
            return null;
        }

        // adapt this if your record accessor is different
        var developerId = developer.getId() != null ? developer.getId().id() : null;

        return new DeveloperJpaEntity(
                developerId,
                developer.getName(),
                developer.getEmail(),
                new ArrayList<>() // games later
        );
    }
}
