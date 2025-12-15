package be.kdg.sillysealplatform.platform.adapter.in.response;

import be.kdg.sillysealplatform.platform.domain.enums.GameTags;
import be.kdg.sillysealplatform.platform.domain.value.Game;

import java.util.List;

public record PlatformGameDetailsResponse(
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
        List<PlatformGameAchievementResponse> achievements,
        String url
) {
    public static PlatformGameDetailsResponse fromDomain(Game game) {
        var achievementDtos = game.achievements() == null
                ? List.<PlatformGameAchievementResponse>of()
                : game.achievements().stream()
                .map(PlatformGameAchievementResponse::fromDomain)
                .toList();

        return new PlatformGameDetailsResponse(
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
                achievementDtos,
                game.url()
        );
    }
}
