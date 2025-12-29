package be.kdg.sillysealplatform.developer;

import be.kdg.sillysealplatform.developer.adapter.out.jpa.entity.AdministratorJpaEntity;
import be.kdg.sillysealplatform.developer.adapter.out.jpa.entity.DeveloperJpaEntity;
import be.kdg.sillysealplatform.developer.adapter.out.jpa.entity.GameJpaEntity;
import be.kdg.sillysealplatform.developer.domain.GameStatus;
import be.kdg.sillysealplatform.support.TestHelper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.authentication;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class RejectGameIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TestHelper testHelper;

    private AdministratorJpaEntity admin;
    private DeveloperJpaEntity developer;
    private GameJpaEntity game;

    @BeforeEach
    void setUp() {
        testHelper.cleanUp();

        admin = testHelper.createAdmin();
        developer = testHelper.createDeveloper();

        // Game must be READY_FOR_PUBLISHING so domain reject() allows it
        game = testHelper.createGame(
                developer.getId(),
                "Game To Reject",
                "Some description",
                GameStatus.READY_FOR_PUBLISHING
        );
    }

    @AfterEach
    void tearDown() {
        testHelper.cleanUp();
    }

    @Test
    void adminCanRejectReadyForPublishingGame() throws Exception {
        String body = """
                { "action": "MARK_REJECTED" }
                """;

        mockMvc.perform(
                        patch("/api/games/{id}/status", game.getId())
                                .with(authentication(testHelper.createAdminAuthentication(admin)))
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(body)
                )
                .andExpect(status().isNoContent());

        GameJpaEntity updated = testHelper.findGameById(game.getId());
        assertEquals(GameStatus.REJECTED, updated.getStatus());
    }

    @Test
    void developerCannotRejectGame() throws Exception {
        String body = """
                { "action": "MARK_REJECTED" }
                """;

        mockMvc.perform(
                        patch("/api/games/{id}/status", game.getId())
                                .with(authentication(testHelper.createDeveloperAuthentication(developer)))
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(body)
                )
                .andExpect(status().isForbidden());

        GameJpaEntity unchanged = testHelper.findGameById(game.getId());
        assertEquals(GameStatus.READY_FOR_PUBLISHING, unchanged.getStatus());
    }
}

