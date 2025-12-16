package be.kdg.sillysealplatform.platform.adapter.in.response;

import be.kdg.sillysealplatform.platform.domain.GameSession;

import java.time.LocalDateTime;

public record GameSessionResponse(
        LocalDateTime date,
        String result
) {
    public static GameSessionResponse from(GameSession session) {
        return new GameSessionResponse(session.getDate(),session.getResult().toString());
    }
}
