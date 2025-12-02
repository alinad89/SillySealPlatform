package be.kdg.sillysealplatform.platform.port.in.command;

import be.kdg.sillysealplatform.platform.domain.enums.GameTags;
import be.kdg.sillysealplatform.platform.domain.value.Achievement;
import be.kdg.sillysealplatform.platform.domain.value.AchievementId;
import be.kdg.sillysealplatform.platform.domain.value.GameId;

import java.util.List;

public record RegisterGameCommand(
        GameId id,
        String name,
        String description,
        String thumbnail,
        String coverImageUrl,
        String rules,
        String shortDescription,
        List<GameTags> tags,
        String version,
        List<Achievement> achievements,
        String url,
        String developerName
) {
}
