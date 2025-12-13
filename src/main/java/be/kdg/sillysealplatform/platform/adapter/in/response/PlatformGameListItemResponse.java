package be.kdg.sillysealplatform.platform.adapter.in.response;

import be.kdg.sillysealplatform.platform.domain.enums.GameTags;
import be.kdg.sillysealplatform.platform.domain.value.Game;

import java.util.List;

public record PlatformGameListItemResponse(
        String id,
        String key,
        String name,
        String description,
        String thumbnailUrl,
        String coverImageUrl,
        String rules,
        String shortDescription,
        List<GameTags> tags,
        String version,
        String url
) {
    public static PlatformGameListItemResponse fromDomain(Game game) {
        return new PlatformGameListItemResponse(
                game.id().id().toString(),
                game.id().id().toString(),
                game.name(),
                game.description(),
                game.thumbnailUrl(),
                game.coverImageUrl(),
                game.rules(),
                game.shortDescription(),
                game.tags(),
                game.version(),
                game.url()
        );
    }
}
