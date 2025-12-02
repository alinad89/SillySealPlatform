package be.kdg.sillysealplatform.platform.domain.value;

import be.kdg.sillysealplatform.platform.domain.enums.GameTags;

import java.util.List;
import java.util.UUID;

public record Game(
        GameId id,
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
    public static Game project(GameId id,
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
                              String developerName) {
        return new Game(
                id,
                name,description,
                thumbnailUrl,
                coverImageUrl,
                rules,
                shortDescription,
                version,
                tags,
                achievements,
                url,
                developerName
        );
    }
}
