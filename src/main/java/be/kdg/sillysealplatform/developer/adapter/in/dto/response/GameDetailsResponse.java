package be.kdg.sillysealplatform.developer.adapter.in.dto.response;

import be.kdg.sillysealplatform.developer.domain.game.Game;
import be.kdg.sillysealplatform.developer.domain.GameStatus;
import be.kdg.sillysealplatform.developer.domain.GameTags;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record GameDetailsResponse(
        UUID id,
        String name,
        String description,
        String shortDescription,
        String rules,
        String version,
        List<GameTags> tags,
        String thumbnailUrl,
        String coverImageUrl,
        String backendBundleUrl,
        GameStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static GameDetailsResponse fromDomain(Game game) {
        return new GameDetailsResponse(
                game.getId().id(),
                game.getName(),
                game.getDescription(),
                game.getShortDescription(),
                game.getRules(),
                game.getVersion(),
                game.getTags(),
                game.getThumbnailUrl(),
                game.getCoverImageUrl(),
                game.getBackendBundleUrl(),
                game.getStatus(),
                game.getCreatedAt(),
                game.getUpdatedAt()
        );
    }
}
