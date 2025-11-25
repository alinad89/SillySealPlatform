// be/kdg/sillysealplatform/developer/adapters/in/dto/response/DeveloperGameListItemResponse.java
package be.kdg.sillysealplatform.developer.adapters.in.dto.response;

import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.domain.GameStatus;

import java.util.List;
import java.util.UUID;

public record DeveloperGameListItemResponse(
        UUID id,
        String name,
        String shortDescription,
        String version,
        GameStatus status,
        String thumbnailUrl,
        List<String> tags
) {
    public static DeveloperGameListItemResponse fromDomain(Game game) {
        return new DeveloperGameListItemResponse(
                game.getId().id(),
                game.getName(),
                game.getShortDescription(),
                game.getVersion(),
                game.getStatus(),
                game.getThumbnailUrl(),
                game.getTags().stream().map(Enum::name).toList()
        );
    }
}
