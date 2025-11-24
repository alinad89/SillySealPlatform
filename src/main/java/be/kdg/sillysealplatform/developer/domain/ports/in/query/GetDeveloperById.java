package be.kdg.sillysealplatform.developer.domain.ports.in.query;

import be.kdg.sillysealplatform.developer.domain.DeveloperId;

public record GetDeveloperById(
        DeveloperId developerId
) {
}
