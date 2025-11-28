package be.kdg.sillysealplatform.developer.domain;


import java.util.UUID;


public record Achievement(AchievementId id, String name, String instructions, String iconUrl) {
    static Achievement create(String name, String instructions, String iconUrl) {
        return new Achievement(new AchievementId(UUID.randomUUID()), name, instructions, iconUrl);
    }

    public static Achievement rehydrate(
            AchievementId id,
            String name,
            String instructions,
            String iconUrl
    ) {
        return new Achievement(id, name, instructions, iconUrl);
    }

}
