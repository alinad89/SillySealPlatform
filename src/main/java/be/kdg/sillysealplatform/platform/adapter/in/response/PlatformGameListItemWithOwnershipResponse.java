package be.kdg.sillysealplatform.platform.adapter.in.response;

import be.kdg.sillysealplatform.platform.domain.enums.GameTags;
import be.kdg.sillysealplatform.platform.domain.value.Game;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@EqualsAndHashCode(callSuper = true)
public class PlatformGameListItemWithOwnershipResponse extends PlatformGameListItemResponse {
    private final boolean owned;

    public PlatformGameListItemWithOwnershipResponse(
            String id,
            String name,
            String description,
            String thumbnailUrl,
            String coverImageUrl,
            String rules,
            String shortDescription,
            List<GameTags> tags,
            String version,
            BigDecimal priceAmount,
            boolean owned
    ) {
        super(
                id,
                name,
                description,
                thumbnailUrl,
                coverImageUrl,
                rules,
                shortDescription,
                tags,
                version,
                priceAmount
        );
        this.owned = owned;
    }

    public static PlatformGameListItemWithOwnershipResponse fromDomain(Game game, boolean owned) {
        return new PlatformGameListItemWithOwnershipResponse(
                game.id().id().toString(),
                game.name(),
                game.description(),
                game.thumbnailUrl(),
                game.coverImageUrl(),
                game.rules(),
                game.shortDescription(),
                game.tags(),
                game.version(),
                game.price().amount(),
                owned
        );
    }
}
