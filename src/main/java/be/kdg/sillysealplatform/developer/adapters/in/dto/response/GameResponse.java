package be.kdg.sillysealplatform.developer.adapters.in.dto.response;

import java.util.List;
import java.util.UUID;

public record GameResponse(
        UUID id,
        String key,
        String name,
        String description,
        String thumbnailUrl,
        String coverImageUrl,
        String rules,
        String shortDescription,
        List<String> tags,
        String version,
        String url,
        String status
) {
}
