package be.kdg.sillysealplatform.developer;

import be.kdg.sillysealplatform.developer.adapters.out.entity.DeveloperJpaEntity;
import be.kdg.sillysealplatform.developer.adapters.out.entity.GameJpaEntity;
import be.kdg.sillysealplatform.developer.domain.GameStatus;
import be.kdg.sillysealplatform.support.TestHelper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.authentication;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@ActiveProfiles("test")
class GameRemovalIntegrationTest {

    @Autowired MockMvc mockMvc;
    @Autowired TestHelper testHelper;

    private DeveloperJpaEntity developer;

    @BeforeEach
    void setUp() {
        developer = testHelper.createDeveloper();
    }

    @AfterEach
    void tearDown() {
        testHelper.cleanUp();
    }

    @Test
    void shouldRemoveGameWhenOwnedByDeveloper() throws Exception {
        GameJpaEntity game = testHelper.createGame(developer.getId(), "Removable Game");

        mockMvc.perform(delete("/api/games/{id}", game.getId())
                        .with(csrf())
                        .with(authentication(testHelper.createDeveloperAuthentication(developer))))
                .andExpect(status().isNoContent());

        List<GameJpaEntity> games = testHelper.findGamesByDeveloperId(developer.getId());
        assertTrue(games.isEmpty());
    }

    @Test
    void shouldReturnForbiddenWhenRemovingGameFromAnotherDeveloper() throws Exception {
        GameJpaEntity game = testHelper.createGame(developer.getId(), "Foreign Game");
        DeveloperJpaEntity otherDeveloper = testHelper.createDeveloper("Another Dev", "another@test.com");

        mockMvc.perform(delete("/api/games/{id}", game.getId())
                        .with(csrf())
                        .with(authentication(testHelper.createDeveloperAuthentication(otherDeveloper))))
                .andExpect(status().isForbidden());

        GameJpaEntity stillThere = testHelper.findGameById(game.getId());
        assertEquals("Foreign Game", stillThere.getName());
    }

    @Test
    void shouldReturnConflictWhenGameIsOnline() throws Exception {
        GameJpaEntity onlineGame = testHelper.createGame(
                developer.getId(),
                "Online Game",
                "Desc",
                GameStatus.ONLINE
        );

        mockMvc.perform(delete("/api/games/{id}", onlineGame.getId())
                        .with(csrf())
                        .with(authentication(testHelper.createDeveloperAuthentication(developer))))
                .andExpect(status().isConflict());

        GameJpaEntity persisted = testHelper.findGameById(onlineGame.getId());
        assertEquals(GameStatus.ONLINE, persisted.getStatus());
    }

    @Test
    void shouldReturnNotFoundWhenGameDoesNotExist() throws Exception {
        UUID nonExistingId = UUID.randomUUID();

        mockMvc.perform(delete("/api/games/{id}", nonExistingId)
                        .with(csrf())
                        .with(authentication(testHelper.createDeveloperAuthentication(developer))))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldReturnUnauthorizedWhenNotAuthenticated() throws Exception {
        GameJpaEntity game = testHelper.createGame(developer.getId(), "Needs Auth");

        mockMvc.perform(delete("/api/games/{id}", game.getId())
                        .with(csrf()))
                .andExpect(status().isUnauthorized());

        assertFalse(testHelper.findGamesByDeveloperId(developer.getId()).isEmpty());
        assertNotNull(testHelper.findGameById(game.getId()));
    }
}
