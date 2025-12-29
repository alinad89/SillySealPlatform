package be.kdg.sillysealplatform.developer.adapter.in.dto.response;

import be.kdg.sillysealplatform.developer.domain.game.Game;
import be.kdg.sillysealplatform.developer.domain.GameStatus;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record DeveloperGameListItemResponse(
        UUID id,
        String name,
        String description,
        String thumbnailUrl,
        String coverImageUrl,
        String rules,
        String shortDescription,
        List<String> tags,
        String version,
        GameStatus status,
        BigDecimal priceAmount
) {
    public static DeveloperGameListItemResponse fromDomain(Game game) {
        return new DeveloperGameListItemResponse(
                game.getId().id(),
                game.getName(),
                game.getDescription(),
                game.getThumbnailUrl(),
                game.getCoverImageUrl(),
                game.getRules(),
                game.getShortDescription(),
                game.getTags().stream().map(Enum::name).toList(),
                game.getVersion(),
                game.getStatus(),
                game.getPrice().amount()
        );
    }
}
