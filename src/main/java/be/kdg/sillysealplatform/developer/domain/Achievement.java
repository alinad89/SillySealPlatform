package be.kdg.sillysealplatform.developer.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
@AllArgsConstructor
public final class Achievement {

    private final AchievementId id;
    private String name;
    private String instructions;
    private String iconUrl;


    public static Achievement create(String name, String instructions, String iconUrl) {
        return new Achievement(new AchievementId(java.util.UUID.randomUUID()), name, instructions, iconUrl);
    }

    public static Achievement rehydrate(AchievementId id, String name, String instructions, String iconUrl) {
        return new Achievement(id, name, instructions, iconUrl);
    }

    public void update(String name, String instructions, String iconUrl) {
        this.name = name;
        this.instructions = instructions;
        this.iconUrl = iconUrl;
    }
}
