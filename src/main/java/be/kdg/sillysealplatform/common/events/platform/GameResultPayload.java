package be.kdg.sillysealplatform.common.events.platform;

public record GameResultPayload(
    String playerId,
    GameResultEnumPayload result
) {
}
