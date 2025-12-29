package be.kdg.sillysealplatform.developer.port.in.dto.command;

import be.kdg.sillysealplatform.developer.domain.value.id.ExternalUserReference;
import be.kdg.sillysealplatform.developer.domain.value.id.GameId;
import be.kdg.sillysealplatform.developer.domain.GameTags;

import java.util.List;

public record EditGameCommand(
        GameId gameId,
        ExternalUserReference developerReference, // from JWT

        String description,
        String rules,
        String shortDescription,
        List<GameTags> tags,
        String version,

        String thumbnailUrl,
        String coverImageUrl,
        String backendBundleUrl,
        String frontendBundleUrl
) {
}
