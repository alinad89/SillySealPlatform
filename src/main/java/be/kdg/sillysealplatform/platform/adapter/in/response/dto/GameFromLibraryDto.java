package be.kdg.sillysealplatform.platform.adapter.in.response.dto;

import java.util.List;

public record GameFromLibraryDto(
        String id,
        String name,
        String description,
        String thumbnailUrl,
        String coverImageUrl,
        String rules,
        String shortDescription,
        List<String> tags,
        String version,
        List<AchievementFromLibraryDto> achievements
) {
}
