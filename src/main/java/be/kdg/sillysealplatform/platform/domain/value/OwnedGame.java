package be.kdg.sillysealplatform.platform.domain.value;

import java.util.List;

public record OwnedGame(
        Game game,
        boolean favourite,
        List<AchievementId> achievementsObtained
) {
}
