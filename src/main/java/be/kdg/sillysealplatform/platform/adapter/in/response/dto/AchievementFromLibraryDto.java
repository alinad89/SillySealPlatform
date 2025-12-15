package be.kdg.sillysealplatform.platform.adapter.in.response.dto;

public record AchievementFromLibraryDto(
        String id,
        String name,
        String iconUrl,
        String instructions,
        boolean achievementsObtained
) {
}
