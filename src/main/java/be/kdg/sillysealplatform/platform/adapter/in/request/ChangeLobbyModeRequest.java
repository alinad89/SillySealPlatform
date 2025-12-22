package be.kdg.sillysealplatform.platform.adapter.in.request;

import be.kdg.sillysealplatform.platform.adapter.in.request.dto.LobbyMode;
import be.kdg.sillysealplatform.platform.domain.enums.AiType;

public record ChangeLobbyModeRequest(
    LobbyMode desiredMode
) {
}
