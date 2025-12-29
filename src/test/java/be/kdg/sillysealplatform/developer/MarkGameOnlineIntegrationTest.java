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
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class MarkGameOnlineIntegrationTest {



    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TestHelper testHelper;

    private AdministratorJpaEntity admin;
    private DeveloperJpaEntity developer;
    private GameJpaEntity readyGame;

    @BeforeEach
    void setUp() {
        testHelper.cleanUp();

        admin = testHelper.createAdmin();
        developer = testHelper.createDeveloper();

        // Game that is already READY_FOR_PUBLISHING (valid for going ONLINE)
        readyGame = testHelper.createGame(
                developer.getId(),
                "Game To Publish",
                "Some description",
                GameStatus.READY_FOR_PUBLISHING
        );
    }

    @AfterEach
    void tearDown() {
        testHelper.cleanUp();
    }

    @Test
    void adminCanMarkReadyGameOnline() throws Exception {
        String body = """
                { "action": "MARK_ONLINE" }
                """;

        mockMvc.perform(
                        patch("/api/games/{id}/status", readyGame.getId())
                                .with(authentication(testHelper.createAdminAuthentication(admin)))
                                .with(csrf())
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(body)
                )
                .andDo(print())
                .andExpect(status().isNoContent());

        GameJpaEntity updated = testHelper.findGameById(readyGame.getId());
        assertEquals(GameStatus.ONLINE, updated.getStatus());
    }

    @Test
    void developerCannotMarkGameOnline() throws Exception {
        String body = """
                { "action": "MARK_ONLINE" }
                """;

        mockMvc.perform(
                        patch("/api/games/{id}/status", readyGame.getId())
                                .with(authentication(testHelper.createDeveloperAuthentication(developer)))
                                .with(csrf())
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(body)
                )
                .andExpect(status().isForbidden());

        GameJpaEntity unchanged = testHelper.findGameById(readyGame.getId());
        assertEquals(GameStatus.READY_FOR_PUBLISHING, unchanged.getStatus());
    }

    @Test
    void adminCannotMarkNonReadyGameOnline() throws Exception {
        GameJpaEntity inDevGame = testHelper.createGame(
                developer.getId(),
                "In Dev Game",
                "Some description",
                GameStatus.IN_DEVELOPMENT
        );

        String body = """
                { "action": "MARK_ONLINE" }
                """;

        mockMvc.perform(
                        patch("/api/games/{id}/status", inDevGame.getId())
                                .with(authentication(testHelper.createAdminAuthentication(admin)))
                                .with(csrf())
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(body)
                )
                .andExpect(status().isBadRequest());

        GameJpaEntity unchanged = testHelper.findGameById(inDevGame.getId());
        assertEquals(GameStatus.IN_DEVELOPMENT, unchanged.getStatus());
    }

}
