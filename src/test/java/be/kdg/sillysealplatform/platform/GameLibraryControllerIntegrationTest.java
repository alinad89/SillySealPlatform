package be.kdg.sillysealplatform.platform;

import be.kdg.sillysealplatform.config.CustomPrincipal;
import be.kdg.sillysealplatform.platform.domain.GameLibrary;
import be.kdg.sillysealplatform.platform.domain.enums.GameTags;
import be.kdg.sillysealplatform.platform.domain.value.Achievement;
import be.kdg.sillysealplatform.platform.domain.value.AchievementId;
import be.kdg.sillysealplatform.platform.domain.value.Game;
import be.kdg.sillysealplatform.platform.domain.value.GameId;
import be.kdg.sillysealplatform.platform.domain.value.GameLibraryId;
import be.kdg.sillysealplatform.platform.domain.value.OwnedGame;
import be.kdg.sillysealplatform.platform.port.in.GameLibraryQuery;
import be.kdg.sillysealplatform.platform.port.in.query.QueryGameLibraryForUser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.authentication;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@ActiveProfiles("test")
class GameLibraryControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private GameLibraryQuery gameLibraryQuery;

    private String playerSub;
    private String playerEmail;
    private String playerUsername;

    @BeforeEach
    void setUp() {
        playerSub = UUID.randomUUID().toString();
        playerEmail = "player+" + UUID.randomUUID() + "@test.com";
        playerUsername = "Player-" + UUID.randomUUID().toString().substring(0, 8);
    }

    @Test
    void shouldReturnGameLibraryForAuthenticatedPlayer() throws Exception {
        var achievementId = new AchievementId(UUID.randomUUID());
        var achievement = new Achievement(
                achievementId,
                "First Win",
                "https://example.com/icon.png",
                "Win your first match"
        );

        var gameId = new GameId(UUID.randomUUID());
        var game = Game.project(
                gameId,
                "Demo Game",
                "Demo description",
                "https://example.com/thumb.png",
                "https://example.com/cover.png",
                "Follow the rules",
                "Short description",
                "1.0.0",
                List.of(GameTags.RACING),
                List.of(achievement),
                "https://example.com/play",
                false
        );

        var ownedGame = new OwnedGame(game, true, new ArrayList<>(List.of(achievementId)));
        var gameLibrary = GameLibrary.rehydrate(GameLibraryId.random(), new ArrayList<>(List.of(ownedGame)));

        QueryGameLibraryForUser query = new QueryGameLibraryForUser(playerSub);
        when(gameLibraryQuery.query(query)).thenReturn(gameLibrary);

        mockMvc.perform(get("/api/game-libraries/me")
                        .with(authentication(playerAuthentication())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].favourite").value(true))
                .andExpect(jsonPath("$[0].game.id").value(gameId.id().toString()))
                .andExpect(jsonPath("$[0].game.name").value("Demo Game"))
                .andExpect(jsonPath("$[0].game.tags[0]").value(GameTags.RACING.toString()))
                .andExpect(jsonPath("$[0].game.achievements[0].id").value(achievementId.id().toString()))
                .andExpect(jsonPath("$[0].game.achievements[0].achievementsObtained").value(true));

        verify(gameLibraryQuery).query(query);
    }

    @Test
    void shouldRejectWhenNotAuthenticated() throws Exception {
        mockMvc.perform(get("/api/game-libraries/me"))
                .andExpect(status().isUnauthorized());
        verifyNoInteractions(gameLibraryQuery);
    }

    private UsernamePasswordAuthenticationToken playerAuthentication() {
        CustomPrincipal principal = new CustomPrincipal(
                playerSub,
                Set.of("player"),
                playerEmail,
                playerUsername
        );

        return new UsernamePasswordAuthenticationToken(
                principal,
                null,
                List.of(new SimpleGrantedAuthority("ROLE_PLAYER"))
        );
    }
}
