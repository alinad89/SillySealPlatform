package be.kdg.sillysealplatform.developer.port.in.dto.command;

import be.kdg.sillysealplatform.common.events.developer.MctsConfig;
import be.kdg.sillysealplatform.common.events.SelfPlayDifficulty;
import be.kdg.sillysealplatform.developer.domain.value.id.ExternalUserReference;
import be.kdg.sillysealplatform.developer.domain.value.id.GameId;

public record TriggerSelfPlayCommand(
        GameId gameId,
        ExternalUserReference adminReference,
        Integer episodes,
        SelfPlayDifficulty playerOneDifficulty,
        SelfPlayDifficulty playerTwoDifficulty,
        MctsConfig mctsConfig
) {
}
