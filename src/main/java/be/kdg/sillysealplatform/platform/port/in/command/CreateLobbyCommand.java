package be.kdg.sillysealplatform.platform.port.in.command;

import be.kdg.sillysealplatform.common.events.SelfPlayDifficulty;
import be.kdg.sillysealplatform.platform.domain.enums.AiType;
import be.kdg.sillysealplatform.platform.domain.value.GameId;

public record CreateLobbyCommand(
        String sub,
        GameId gameId,
        AiType aiType,
        SelfPlayDifficulty aiDifficulty
) {
}
