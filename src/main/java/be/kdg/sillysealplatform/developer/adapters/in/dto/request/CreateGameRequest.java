package be.kdg.sillysealplatform.developer.adapters.in.dto.request;

import java.util.List;
import java.util.UUID;

public record CreateGameRequest(
        String key,
        String name,
        String description,
        String rules,
        String shortDescription,
        List<String> tags,
        String version,
        String url
) {
}
