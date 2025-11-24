package be.kdg.sillysealplatform.developer.domain.ports.in.command;

import be.kdg.sillysealplatform.developer.domain.DeveloperId;

import java.util.List;

public record CreateGameCommand(
        DeveloperId developerId,
        String key,
        String name,
        String description,
        String shortDescription,
        String rules,
        String version,
        List<String> tags,
        String url,
        String thumbnailUrl,
        String coverImageUrl,
        String backendBundleUrl,
        String frontendBundleUrl
) {
}
