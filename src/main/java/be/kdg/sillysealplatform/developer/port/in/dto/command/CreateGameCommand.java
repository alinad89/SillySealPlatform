package be.kdg.sillysealplatform.developer.port.in.dto.command;

import be.kdg.sillysealplatform.developer.domain.value.id.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.value.GamePrice;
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
