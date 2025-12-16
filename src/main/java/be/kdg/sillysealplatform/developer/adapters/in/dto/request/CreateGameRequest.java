package be.kdg.sillysealplatform.developer.adapters.in.dto.request;

import be.kdg.sillysealplatform.developer.domain.GameTags;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record CreateGameRequest(
        String name,
        String description,
        String rules,
        String shortDescription,
        List<GameTags> tags,
        String version,
        String url, // option 1 - no url, option 2 - yes
        BigDecimal priceUnits
) {
}
