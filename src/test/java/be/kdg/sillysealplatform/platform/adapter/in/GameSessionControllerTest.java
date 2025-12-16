package be.kdg.sillysealplatform.platform.adapter.in;

import be.kdg.sillysealplatform.config.CustomPrincipal;
import be.kdg.sillysealplatform.platform.domain.GameSession;
import be.kdg.sillysealplatform.platform.domain.enums.GameResult;
import be.kdg.sillysealplatform.platform.domain.value.GameId;
import be.kdg.sillysealplatform.platform.domain.value.GameSessionId;
import be.kdg.sillysealplatform.platform.port.in.FetchGameSessionForSpecificGamePort;
import be.kdg.sillysealplatform.platform.port.in.FetchGameSessionsForSpecificGamePort;
import be.kdg.sillysealplatform.platform.port.in.query.FetchGameSessionQuery;
import be.kdg.sillysealplatform.platform.port.in.query.FetchGameSessionsQuery;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.security.authentication.TestingAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.reset;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.authentication;

@WebMvcTest(controllers = GameSessionController.class)
@AutoConfigureMockMvc(addFilters = false)
@Import(GameSessionControllerTest.TestConfig.class)
class GameSessionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private FetchGameSessionForSpecificGamePort fetchGameSessionForSpecificGamePort;

    @Autowired
    private FetchGameSessionsForSpecificGamePort fetchGameSessionsForSpecificGamePort;

    private CustomPrincipal principal;
    private TestingAuthenticationToken authentication;

    @BeforeEach
    void setUp() {
        reset(fetchGameSessionForSpecificGamePort, fetchGameSessionsForSpecificGamePort);
        principal = new CustomPrincipal("subject-123", Set.of("ROLE_USER"), "user@test.com", "user");
        authentication = new TestingAuthenticationToken(principal, null, "ROLE_USER");
        authentication.setAuthenticated(true);
        SecurityContextHolder.getContext().setAuthentication(authentication);
    }

    @AfterEach
    void tearDown() {
        SecurityContextHolder.clearContext();
    }

    @Test
    void getGameSessions_returnsSessionsForGame() throws Exception {
        var gameId = UUID.randomUUID();
        var sessions = List.of(
                GameSession.rehydrate(new GameSessionId(UUID.randomUUID()), LocalDateTime.parse("2024-01-01T10:00:00"), GameResult.WIN),
                GameSession.rehydrate(new GameSessionId(UUID.randomUUID()), LocalDateTime.parse("2024-01-02T12:30:00"), GameResult.DRAW)
        );

        when(fetchGameSessionsForSpecificGamePort.handle(new FetchGameSessionsQuery(principal.subjectId(), new GameId(gameId))))
                .thenReturn(sessions);

        mockMvc.perform(get("/api/games/{gameId}/game-sessions", gameId)
                        .with(authentication(authentication)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].date").value("2024-01-01T10:00:00"))
                .andExpect(jsonPath("$[0].result").value(GameResult.WIN.name()))
                .andExpect(jsonPath("$[1].result").value(GameResult.DRAW.name()));

        var captor = ArgumentCaptor.forClass(FetchGameSessionsQuery.class);
        verify(fetchGameSessionsForSpecificGamePort).handle(captor.capture());
        var capturedQuery = captor.getValue();
        assertThat(capturedQuery.externalReference()).isEqualTo(principal.subjectId());
        assertThat(capturedQuery.gameId().id()).isEqualTo(gameId);
    }

    @Test
    void getSingleGameSession_returnsSession() throws Exception {
        var gameId = UUID.randomUUID();
        var sessionId = UUID.randomUUID();
        var session = GameSession.rehydrate(new GameSessionId(sessionId), LocalDateTime.parse("2024-01-03T15:45:00"), GameResult.LOSE);

        when(fetchGameSessionForSpecificGamePort.handle(new FetchGameSessionQuery(principal.subjectId(), new GameId(gameId), new GameSessionId(sessionId))))
                .thenReturn(session);

        mockMvc.perform(get("/api/games/{gameId}/game-sessions/{id}", gameId, sessionId)
                        .with(authentication(authentication)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.date").value("2024-01-03T15:45:00"))
                .andExpect(jsonPath("$.result").value(GameResult.LOSE.name()));

        var captor = ArgumentCaptor.forClass(FetchGameSessionQuery.class);
        verify(fetchGameSessionForSpecificGamePort).handle(captor.capture());
        var capturedQuery = captor.getValue();
        assertThat(capturedQuery.externalReference()).isEqualTo(principal.subjectId());
        assertThat(capturedQuery.gameId().id()).isEqualTo(gameId);
        assertThat(capturedQuery.gameSessionId().id()).isEqualTo(sessionId);
    }

    @TestConfiguration
    static class TestConfig {
        @Bean
        FetchGameSessionForSpecificGamePort fetchGameSessionForSpecificGamePort() {
            return mock(FetchGameSessionForSpecificGamePort.class);
        }

        @Bean
        FetchGameSessionsForSpecificGamePort fetchGameSessionsForSpecificGamePort() {
            return mock(FetchGameSessionsForSpecificGamePort.class);
        }
    }
}
