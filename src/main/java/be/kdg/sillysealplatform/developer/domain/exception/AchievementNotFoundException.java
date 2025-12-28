package be.kdg.sillysealplatform.developer.domain.exception;

import be.kdg.sillysealplatform.developer.domain.value.id.AchievementId;

public class AchievementNotFoundException extends RuntimeException {
    public AchievementNotFoundException(AchievementId id) {
        super("Achievement " + id.id() + " not found");
    }
}
