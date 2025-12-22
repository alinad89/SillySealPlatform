package be.kdg.sillysealplatform.platform.domain.value;

import be.kdg.sillysealplatform.platform.domain.enums.GameResult;

public record SessionResult(
    String playerExternalReference,
    GameResult result
) {
}
