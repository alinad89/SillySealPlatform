package be.kdg.sillysealplatform.platform;

import be.kdg.sillysealplatform.config.CustomPrincipal;
import be.kdg.sillysealplatform.platform.adapter.out.entity.GameProjectionJpaEntity;
import be.kdg.sillysealplatform.platform.adapter.out.entity.LobbyJpaEntity;
import be.kdg.sillysealplatform.platform.adapter.out.repository.GameProjectionJpaRepository;
import be.kdg.sillysealplatform.platform.adapter.out.repository.LobbyMembershipJpaRepository;
import be.kdg.sillysealplatform.platform.domain.enums.AiType;
import be.kdg.sillysealplatform.platform.domain.enums.GameTags;
import be.kdg.sillysealplatform.platform.domain.enums.LobbyStatus;
import be.kdg.sillysealplatform.support.TestHelper;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.support.TransactionTemplate;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import static org.hamcrest.Matchers.notNullValue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.authentication;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@ActiveProfiles("test")
class LobbyCreationIntegrationTest {

    @Autowired MockMvc mockMvc;
    @Autowired ObjectMapper objectMapper;
    @Autowired TestHelper testHelper;
    @Autowired LobbyMembershipJpaRepository lobbyMembershipJpaRepository;
    @Autowired GameProjectionJpaRepository gameProjectionJpaRepository;
    @Autowired TransactionTemplate transactionTemplate;
    @Autowired JdbcTemplate jdbcTemplate;

    private static final String DEFAULT_PLAYER_SUB = "player-subject";
    private static final String DEFAULT_PLAYER_EMAIL = "player@test.com";
    private static final String DEFAULT_PLAYER_USERNAME = "Player One";

    private String currentPlayerSub;
    private String currentPlayerEmail;
    private String currentPlayerUsername;

    @BeforeEach
    void setUp() {
        // no-op for now
    }

    @AfterEach
    void tearDown() {
        transactionTemplate.executeWithoutResult(status -> {
            lobbyMembershipJpaRepository.deleteAll();
            gameProjectionJpaRepository.deleteAll();
        });
        testHelper.cleanUp();
    }

    @Test
    void shouldCreateLobby() throws Exception {
        UUID gameId = seedGameProjection();
        String playerId = registerPlayer();

        var result = mockMvc.perform(post("/api/lobbies")
                        .with(authentication(playerAuthentication()))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new CreateLobbyPayload(gameId.toString(), AiType.NONE, null))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.lobbyId", notNullValue()))
                .andExpect(jsonPath("$.key", notNullValue()))
                .andReturn();

        String lobbyId = objectMapper.readTree(result.getResponse().getContentAsString())
                .get("lobbyId").asText();

        var savedMembership = lobbyMembershipJpaRepository.findByMember_Id(UUID.fromString(playerId))
                .orElseThrow();
        LobbyJpaEntity savedLobby = savedMembership.getLobby();

        assertEquals(LobbyStatus.WAITING, savedLobby.getStatus());
        assertEquals(AiType.NONE, savedLobby.getAiType());
        assertEquals(gameId, savedLobby.getGame().getId());
        assertEquals(6, savedLobby.getKey().length());
        assertEquals(UUID.fromString(lobbyId), savedLobby.getId());
        assertEquals(UUID.fromString(playerId), savedMembership.getMember().getId());
        assertTrue(savedMembership.getOtherParticipants().isEmpty());
    }

    @Test
    void shouldFailWhenGameDoesNotExist() throws Exception {
        registerPlayer();
        UUID missingGameId = UUID.randomUUID();

        mockMvc.perform(post("/api/lobbies")
                        .with(authentication(playerAuthentication()))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new CreateLobbyPayload(missingGameId.toString(), AiType.NONE, null))))
                .andExpect(status().isInternalServerError());

        Long lobbyCount = jdbcTemplate.queryForObject("select count(*) from lobbies", Long.class);
        assertEquals(0L, lobbyCount != null ? lobbyCount : 0L);
    }

    @Test
    void shouldRejectWhenNotAuthenticated() throws Exception {
        UUID gameId = seedGameProjection();

        mockMvc.perform(post("/api/lobbies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new CreateLobbyPayload(gameId.toString(), AiType.NONE, null))))
                .andExpect(status().isUnauthorized());

        assertEquals(0, lobbyMembershipJpaRepository.count());
    }

    private UUID seedGameProjection() {
        GameProjectionJpaEntity entity = new GameProjectionJpaEntity(
                UUID.randomUUID(),
                "demo-key",
                "Demo Game",
                "Demo description",
                "Demo rules",
                "Demo short",
                "1.0.0",
                BigDecimal.ZERO,
                new HashSet<>(List.of(GameTags.RACING)),
                "https://example.com",
                "https://example.com/thumb.png",
                "https://example.com/cover.png",
                false,
                new HashSet<>()
        );
        return gameProjectionJpaRepository.saveAndFlush(entity).getId();
    }

    private String registerPlayer() throws Exception {
        currentPlayerSub = UUID.randomUUID().toString();
        currentPlayerEmail = "player+" + UUID.randomUUID() + "@test.com";
        currentPlayerUsername = "Player-" + UUID.randomUUID().toString().substring(0, 8);

        var result = mockMvc.perform(post("/api/players")
                        .with(authentication(playerAuthentication()))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andReturn();

        return objectMapper.readTree(result.getResponse().getContentAsString())
                .get("id")
                .asText();
    }

    private UsernamePasswordAuthenticationToken playerAuthentication() {
        CustomPrincipal principal = new CustomPrincipal(
                currentPlayerSub != null ? currentPlayerSub : DEFAULT_PLAYER_SUB,
                Set.of("player"),
                currentPlayerEmail != null ? currentPlayerEmail : DEFAULT_PLAYER_EMAIL,
                currentPlayerUsername != null ? currentPlayerUsername : DEFAULT_PLAYER_USERNAME
        );
        return new UsernamePasswordAuthenticationToken(
                principal,
                null,
                List.of(new SimpleGrantedAuthority("ROLE_PLAYER"))
        );
    }

    private record CreateLobbyPayload(String gameId, AiType aiType, be.kdg.sillysealplatform.common.events.SelfPlayDifficulty aiDifficulty) {
    }
}
