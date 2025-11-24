package be.kdg.sillysealplatform.developer.adapters.in.dto.request;

import be.kdg.sillysealplatform.developer.domain.GameTags;

import java.util.List;

public record EditGameRequest(
        String description,
        String rules,
        String shortDescription,
        List<GameTags> tags,
        String version
) {
}
