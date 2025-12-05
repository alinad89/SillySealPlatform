package be.kdg.sillysealplatform.platform.adapter.in.request;

import be.kdg.sillysealplatform.platform.adapter.in.request.dto.LobbyStatusChangeAction;

public record ChangeLobbyStatusRequest(
        LobbyStatusChangeAction action
) {
}
