package be.kdg.sillysealplatform.developer.domain.ports.in.command;

import be.kdg.sillysealplatform.developer.domain.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.GameId;
import be.kdg.sillysealplatform.developer.domain.GameTags;

import java.util.List;

public record EditGameCommand(
        GameId gameId,
        DeveloperId developerId, // from JWT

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
