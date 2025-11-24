package be.kdg.sillysealplatform.developer.adapters.in.dto.request;

import be.kdg.sillysealplatform.developer.domain.GameStatus;

public record ChangeGameStatusRequest(
        ChangeGameStatusAction action
) {
}
