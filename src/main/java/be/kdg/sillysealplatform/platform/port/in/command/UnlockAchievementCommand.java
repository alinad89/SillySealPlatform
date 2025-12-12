package be.kdg.sillysealplatform.platform.port.in.command;

public record UnlockAchievementCommand(
        String achievementKey,
        String subjectId,
        String gameId
) {
}
