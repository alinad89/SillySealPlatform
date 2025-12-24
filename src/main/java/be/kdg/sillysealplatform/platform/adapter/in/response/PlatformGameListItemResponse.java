package be.kdg.sillysealplatform.platform.adapter.in.response;

import be.kdg.sillysealplatform.platform.domain.enums.GameTags;
import be.kdg.sillysealplatform.platform.domain.value.Game;
import lombok.Getter;
import java.math.BigDecimal;
import java.util.List;

@Getter
public class PlatformGameListItemResponse {
    private final String id;
    private final String name;
    private final String description;
    private final String thumbnailUrl;
    private final String coverImageUrl;
    private final String rules;
    private final String shortDescription;
    private final List<GameTags> tags;
    private final String version;
    private final BigDecimal priceAmount;

    public PlatformGameListItemResponse(
            String id,
            String name,
            String description,
            String thumbnailUrl,
            String coverImageUrl,
            String rules,
            String shortDescription,
            List<GameTags> tags,
            String version,
            BigDecimal priceAmount
    ) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.thumbnailUrl = thumbnailUrl;
        this.coverImageUrl = coverImageUrl;
        this.rules = rules;
        this.shortDescription = shortDescription;
        this.tags = tags;
        this.version = version;
        this.priceAmount = priceAmount;
    }

    public static PlatformGameListItemResponse fromDomain(Game game) {
        return new PlatformGameListItemResponse(
                game.id().id().toString(),
                game.name(),
                game.description(),
                game.thumbnailUrl(),
                game.coverImageUrl(),
                game.rules(),
                game.shortDescription(),
                game.tags(),
                game.version(),
                game.price().amount()
        );
    }
}
