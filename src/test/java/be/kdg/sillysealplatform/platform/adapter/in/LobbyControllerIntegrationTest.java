package be.kdg.sillysealplatform.platform.adapter.in;

import be.kdg.sillysealplatform.config.CustomPrincipal;
import be.kdg.sillysealplatform.platform.adapter.in.request.ChangeLobbyModeRequest;
import be.kdg.sillysealplatform.platform.adapter.in.request.ChangeLobbyStatusRequest;
import be.kdg.sillysealplatform.platform.adapter.in.request.CreateLobbyRequest;
import be.kdg.sillysealplatform.platform.adapter.in.request.dto.LobbyMode;
import be.kdg.sillysealplatform.platform.adapter.in.request.dto.LobbyStatusChangeAction;
import be.kdg.sillysealplatform.platform.domain.enums.AiType;
import be.kdg.sillysealplatform.platform.domain.enums.LobbyStatus;
import be.kdg.sillysealplatform.platform.domain.lobby.Lobby;
import be.kdg.sillysealplatform.platform.domain.value.Game;
import be.kdg.sillysealplatform.platform.domain.value.GameId;
import be.kdg.sillysealplatform.platform.domain.value.GamePrice;
import be.kdg.sillysealplatform.platform.domain.value.LobbyId;
import be.kdg.sillysealplatform.platform.domain.value.LobbyKey;
import be.kdg.sillysealplatform.platform.port.in.query.GetMyLobbyQuery;
import be.kdg.sillysealplatform.platform.port.in.usecase.CreateLobbyUseCase;
import be.kdg.sillysealplatform.platform.port.in.usecase.LeaveLobbyUseCase;
import be.kdg.sillysealplatform.platform.port.in.usecase.SetLobbyModeToPveWithMCTSUseCase;
import be.kdg.sillysealplatform.platform.port.in.usecase.SetLobbyModeToPveWithMLUseCase;
import be.kdg.sillysealplatform.platform.port.in.usecase.SetLobbyModeToPvpUseCase;
import be.kdg.sillysealplatform.platform.port.in.usecase.StartGameUseCase;
import be.kdg.sillysealplatform.platform.port.in.dto.command.CreateLobbyCommand;
import be.kdg.sillysealplatform.platform.port.in.dto.command.SetLobbyModeToPveWithMLCommand;
import be.kdg.sillysealplatform.platform.port.in.dto.command.SetLobbyModeToPvpCommand;
import be.kdg.sillysealplatform.platform.port.in.dto.command.StartGameCommand;
import be.kdg.sillysealplatform.platform.port.in.dto.view.MyLobbyView;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.method.annotation.AuthenticationPrincipalArgumentResolver;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.reset;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.authentication;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = LobbyController.class)
@AutoConfigureMockMvc(addFilters = false)
@Import(LobbyControllerIntegrationTest.TestConfig.class)
@ActiveProfiles("test")
class LobbyControllerIntegrationTest {

    private static final String USER_ID = "user-123";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private CreateLobbyUseCase createLobbyUseCase;
    @Autowired
    private StartGameUseCase startGameUseCase;
    @Autowired
    private GetMyLobbyQuery getMyLobbyQuery;
    @Autowired
    private LeaveLobbyUseCase leaveLobbyUseCase;
    @Autowired
    private SetLobbyModeToPveWithMCTSUseCase setLobbyModeToPveWithMCTSUseCase;
    @Autowired
    private SetLobbyModeToPveWithMLUseCase setLobbyModeToPveWithMLUseCase;
    @Autowired
    private SetLobbyModeToPvpUseCase setLobbyModeToPvpUseCase;

    private Authentication authentication;

    @BeforeEach
    void setUp() {
        reset(
                createLobbyUseCase,
                startGameUseCase,
                getMyLobbyQuery,
                leaveLobbyUseCase,
                setLobbyModeToPveWithMCTSUseCase,
                setLobbyModeToPveWithMLUseCase,
                setLobbyModeToPvpUseCase
        );
        CustomPrincipal principal = new CustomPrincipal(USER_ID, Collections.emptySet(), "user@test.com", "user");
        List<GrantedAuthority> authorities = List.of();
        authentication = new UsernamePasswordAuthenticationToken(principal, "token", authorities);
        SecurityContextHolder.getContext().setAuthentication(authentication);
    }

    @AfterEach
    void tearDown() {
        SecurityContextHolder.clearContext();
    }

    @TestConfiguration
    static class TestConfig implements WebMvcConfigurer {
        @Bean
        CreateLobbyUseCase createLobbyUseCase() {
            return Mockito.mock(CreateLobbyUseCase.class);
        }

        @Bean
        StartGameUseCase startGameUseCase() {
            return Mockito.mock(StartGameUseCase.class);
        }

        @Bean
        GetMyLobbyQuery getMyLobbyQuery() {
            return Mockito.mock(GetMyLobbyQuery.class);
        }

        @Bean
        LeaveLobbyUseCase leaveLobbyUseCase() {
            return Mockito.mock(LeaveLobbyUseCase.class);
        }

        @Bean
        SetLobbyModeToPveWithMCTSUseCase setLobbyModeToPveWithMCTSUseCase() {
            return Mockito.mock(SetLobbyModeToPveWithMCTSUseCase.class);
        }

        @Bean
        SetLobbyModeToPveWithMLUseCase setLobbyModeToPveWithMLUseCase() {
            return Mockito.mock(SetLobbyModeToPveWithMLUseCase.class);
        }

        @Bean
        SetLobbyModeToPvpUseCase setLobbyModeToPvpUseCase() {
            return Mockito.mock(SetLobbyModeToPvpUseCase.class);
        }

        @Override
        public void addArgumentResolvers(List<HandlerMethodArgumentResolver> resolvers) {
            resolvers.add(new AuthenticationPrincipalArgumentResolver());
        }
    }

    private MockHttpServletRequestBuilder authenticated(MockHttpServletRequestBuilder requestBuilder) {
        return requestBuilder.with(authentication(authentication));
    }

    @Test
    void createNewLobby_validRequest_returnsCreatedLobby() throws Exception {
        UUID gameId = UUID.fromString("00000000-0000-0000-0000-000000000001");
        UUID lobbyId = UUID.fromString("00000000-0000-0000-0000-000000000002");
        Lobby lobby = Lobby.rehydrate(
                LobbyId.of(lobbyId),
                new Game(GameId.of(gameId), "Test Game", "desc", "", "", "", "", "", List.of(), List.of(), "", false, new GamePrice(BigDecimal.ZERO)),
                LobbyStatus.WAITING,
                AiType.NONE,
                LobbyKey.from("ABC123")
        );
        when(createLobbyUseCase.handle(new CreateLobbyCommand(USER_ID, GameId.of(gameId)))).thenReturn(lobby);

        CreateLobbyRequest request = new CreateLobbyRequest(gameId.toString());

        mockMvc.perform(authenticated(
                        post("/api/lobbies")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request))
                ))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.lobbyId").value(lobbyId.toString()))
                .andExpect(jsonPath("$.key").value("ABC123"));

        verify(createLobbyUseCase).handle(new CreateLobbyCommand(USER_ID, GameId.of(gameId)));
    }

    @Test
    void createNewLobby_invalidGameId_returnsBadRequest() throws Exception {
        CreateLobbyRequest request = new CreateLobbyRequest("not-a-uuid");

        mockMvc.perform(authenticated(
                        post("/api/lobbies")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request))
                ))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(createLobbyUseCase);
    }

    @Test
    void getMyLobby_noLobby_returns204() throws Exception {
        when(getMyLobbyQuery.getMyLobby(USER_ID)).thenReturn(null);

        mockMvc.perform(authenticated(get("/api/lobbies/me")))
                .andExpect(status().isNoContent());
    }

    @Test
    void getMyLobby_existingLobby_returnsLobbyResponse() throws Exception {
        UUID lobbyId = UUID.fromString("00000000-0000-0000-0000-000000000010");
        UUID gameId = UUID.fromString("00000000-0000-0000-0000-000000000011");
        UUID playerId = UUID.fromString("00000000-0000-0000-0000-000000000012");
        MyLobbyView.GameView gameView = new MyLobbyView.GameView(gameId, "Game Name", "thumb");
        MyLobbyView.PlayerView playerView = new MyLobbyView.PlayerView(playerId, "teammate");
        MyLobbyView view = new MyLobbyView(
                lobbyId,
                "LOBBY1",
                LobbyStatus.WAITING,
                AiType.NONE,
                gameView,
                List.of(playerView),
                true,
                "session-link",
                List.of(playerId)
        );
        when(getMyLobbyQuery.getMyLobby(USER_ID)).thenReturn(view);

        mockMvc.perform(authenticated(get("/api/lobbies/me")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.lobbyId").value(lobbyId.toString()))
                .andExpect(jsonPath("$.lobbyKey").value("LOBBY1"))
                .andExpect(jsonPath("$.status").value(LobbyStatus.WAITING.name()))
                .andExpect(jsonPath("$.aiType").value(AiType.NONE.name()))
                .andExpect(jsonPath("$.game.id").value(gameId.toString()))
                .andExpect(jsonPath("$.game.name").value("Game Name"))
                .andExpect(jsonPath("$.otherParticipants[0].id").value(playerId.toString()))
                .andExpect(jsonPath("$.isOwner").value(true))
                .andExpect(jsonPath("$.gameSessionLink").value("session-link"))
                .andExpect(jsonPath("$.playerIds[0]").value(playerId.toString()));
    }

    @Test
    void leaveLobby_removesUserFromLobby() throws Exception {
        mockMvc.perform(authenticated(delete("/api/lobbies/me")))
                .andExpect(status().isNoContent());

        verify(leaveLobbyUseCase).leaveLobby(USER_ID);
    }

    @Test
    void changeLobbyStatus_startGame_triggersUseCase() throws Exception {
        ChangeLobbyStatusRequest request = new ChangeLobbyStatusRequest(LobbyStatusChangeAction.START_GAME);

        mockMvc.perform(authenticated(
                        patch("/api/lobbies/me/status")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request))
                ))
                .andExpect(status().isAccepted());

        verify(startGameUseCase).handle(new StartGameCommand(USER_ID));
    }

    @Test
    void changeLobbyStatus_withoutAction_doesNotStartGame() throws Exception {
        ChangeLobbyStatusRequest request = new ChangeLobbyStatusRequest(null);

        mockMvc.perform(authenticated(
                        patch("/api/lobbies/me/status")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request))
                ))
                .andExpect(status().isAccepted());

        verify(startGameUseCase, never()).handle(any());
    }

    @Test
    void changeGameMode_withMl_setsLobbyToPveWithMl() throws Exception {
        ChangeLobbyModeRequest request = new ChangeLobbyModeRequest(LobbyMode.PVE_WITH_ML);

        mockMvc.perform(authenticated(
                        patch("/api/lobbies/me/ai-type")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request))
                ))
                .andExpect(status().isNoContent());

        verify(setLobbyModeToPveWithMLUseCase).handle(new SetLobbyModeToPveWithMLCommand(USER_ID));
        verify(setLobbyModeToPvpUseCase, never()).handle(any());
    }

    @Test
    void changeGameMode_withoutAi_setsLobbyToPvp() throws Exception {
        ChangeLobbyModeRequest request = new ChangeLobbyModeRequest(LobbyMode.PVP);

        mockMvc.perform(authenticated(
                        patch("/api/lobbies/me/ai-type")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request))
                ))
                .andExpect(status().isNoContent());

        verify(setLobbyModeToPvpUseCase).handle(new SetLobbyModeToPvpCommand(USER_ID));
        verify(setLobbyModeToPveWithMLUseCase, never()).handle(any());
        verify(setLobbyModeToPveWithMCTSUseCase, never()).handle(any());
    }
}
