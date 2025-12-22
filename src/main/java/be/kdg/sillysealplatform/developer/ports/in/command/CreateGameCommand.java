package be.kdg.sillysealplatform.developer.ports.in.command;

import be.kdg.sillysealplatform.developer.domain.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.GamePrice;
import be.kdg.sillysealplatform.developer.domain.GameTags;

import java.util.List;

public record CreateGameCommand(
        DeveloperId developerId,
        String name,
        String description,
        String shortDescription,
        String rules,
        String version,
        List<GameTags> tags,
        String url,
        String thumbnailUrl,
        String coverImageUrl,
        String backendBundleUrl,
        GamePrice price
) {
}
