package be.kdg.sillysealplatform.developer.ports.in.command;

import be.kdg.sillysealplatform.common.events.MctsConfig;
import be.kdg.sillysealplatform.common.events.SelfPlayDifficulty;
import be.kdg.sillysealplatform.developer.domain.AdministratorId;
import be.kdg.sillysealplatform.developer.domain.GameId;

public record TriggerSelfPlayCommand(
        GameId gameId,
        AdministratorId adminId,
        Integer episodes,
        SelfPlayDifficulty playerOneDifficulty,
        SelfPlayDifficulty playerTwoDifficulty,
        MctsConfig mctsConfig
) {
}
