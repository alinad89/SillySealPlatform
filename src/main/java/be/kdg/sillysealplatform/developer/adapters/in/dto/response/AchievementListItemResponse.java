package be.kdg.sillysealplatform.developer.adapters.in.dto.response;

public record AchievementListItemResponse(
        String id,
        String name,
        String instructions,
        String iconUrl
) {}
