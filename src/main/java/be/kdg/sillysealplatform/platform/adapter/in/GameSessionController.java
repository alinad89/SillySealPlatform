package be.kdg.sillysealplatform.platform.adapter.in;

import be.kdg.sillysealplatform.config.CustomPrincipal;
import be.kdg.sillysealplatform.platform.adapter.in.response.GameSessionResponse;
import be.kdg.sillysealplatform.platform.domain.GameSession;
import be.kdg.sillysealplatform.platform.domain.value.GameId;
import be.kdg.sillysealplatform.platform.domain.value.GameSessionId;
import be.kdg.sillysealplatform.platform.port.in.FetchGameSessionForSpecificGamePort;
import be.kdg.sillysealplatform.platform.port.in.FetchGameSessionsForSpecificGamePort;
import be.kdg.sillysealplatform.platform.port.in.query.FetchGameSessionQuery;
import be.kdg.sillysealplatform.platform.port.in.query.FetchGameSessionsQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class GameSessionController {

    private final FetchGameSessionForSpecificGamePort fetchGameSessionForSpecificGamePort;
    private final FetchGameSessionsForSpecificGamePort fetchGameSessionsForSpecificGamePort;

    @GetMapping({"/games/{gameId}/game-sessions", "/games/{gameId}/game-sessions/me"})
    public ResponseEntity<List<GameSessionResponse>> getGameSessions(@AuthenticationPrincipal CustomPrincipal principal,
                                                                     @PathVariable("gameId") String gameId) {
        List<GameSession> gameSessions = fetchGameSessionsForSpecificGamePort.handle(new FetchGameSessionsQuery(principal.subjectId(), new GameId(UUID.fromString(gameId))));
        if(gameSessions.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(gameSessions.stream().map(GameSessionResponse::from).toList());
    }

    @GetMapping("/games/{gameId}/game-sessions/{id}")
    public ResponseEntity<GameSessionResponse> getGameSession(@AuthenticationPrincipal CustomPrincipal principal,
                                                              @PathVariable("gameId") String gameId,
                                                              @PathVariable("id") String id) {
        var fetchedGameSession = fetchGameSessionForSpecificGamePort.handle(new FetchGameSessionQuery(
                principal.subjectId(),
                new GameId(UUID.fromString(gameId)),
                new GameSessionId(UUID.fromString(id))
        ));
        return ResponseEntity.ok(GameSessionResponse.from(fetchedGameSession));
    }
}
