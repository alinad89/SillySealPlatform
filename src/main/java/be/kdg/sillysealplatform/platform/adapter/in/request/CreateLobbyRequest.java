package be.kdg.sillysealplatform.platform.adapter.in.request;

import be.kdg.sillysealplatform.platform.domain.enums.AiType;
import be.kdg.sillysealplatform.common.events.SelfPlayDifficulty;

public record CreateLobbyRequest(
        String gameId,
        AiType aiType,
        SelfPlayDifficulty aiDifficulty
) {
}
