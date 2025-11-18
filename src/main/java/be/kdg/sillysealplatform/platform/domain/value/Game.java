package be.kdg.sillysealplatform.platform.domain.value;

import be.kdg.sillysealplatform.platform.domain.enums.GameTags;

import java.util.List;
import java.util.UUID;

public record Game(
        UUID id,
        String key,
        String name,
        String description,
        String thumbnailUrl,
        String coverImageUrl,
        String rules,
        String shortDescription,
        String version,
        List<GameTags> tags,
        List<Achievement> achievements,
        String url,
        String developerName
) {
}
