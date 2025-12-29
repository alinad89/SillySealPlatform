package be.kdg.sillysealplatform.developer.adapter.in.dto.response;

import be.kdg.sillysealplatform.developer.domain.game.Game;
import be.kdg.sillysealplatform.developer.domain.GameStatus;
import be.kdg.sillysealplatform.developer.domain.GameTags;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record GameListItemResponse(
        UUID id,
        String name,
        String shortDescription,
        String thumbnailUrl,
        List<GameTags> tags,
        String version,
        GameStatus status,
        LocalDateTime createdAt
) {
    public static GameListItemResponse fromDomain(Game game) {
        return new GameListItemResponse(
                game.getId().id(),
                game.getName(),
                game.getShortDescription(),
                game.getThumbnailUrl(),
                game.getTags(),
                game.getVersion(),
                game.getStatus(),
                game.getCreatedAt()
        );
    }
}
