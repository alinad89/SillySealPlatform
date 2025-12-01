package be.kdg.sillysealplatform.developer;

import be.kdg.sillysealplatform.developer.adapters.out.entity.DeveloperJpaEntity;
import be.kdg.sillysealplatform.developer.adapters.out.entity.GameJpaEntity;
import be.kdg.sillysealplatform.developer.domain.GameStatus;
import be.kdg.sillysealplatform.support.TestHelper;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Profile;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.authentication;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class MarkGameReadyForPublishingIntegrationTest {

    @Autowired
    MockMvc mockMvc;
    @Autowired
    ObjectMapper objectMapper;
    @Autowired
    TestHelper testHelper;


    private DeveloperJpaEntity developer;
    private GameJpaEntity game;



    @BeforeEach
    void setUp() {
        testHelper.cleanUp();
        developer = testHelper.createDeveloper();
        game = testHelper.createGame(developer.getId(), "Visibility Test Game");
    }

    @AfterEach
    void tearDown() {
        testHelper.cleanUp();
    }

    @Test
    void developerCanMarkGameReadyForPublishing() throws Exception {
        // initial state
        assertEquals(GameStatus.IN_DEVELOPMENT,
                testHelper.findGameById(game.getId()).getStatus());

        String body = """
                { "action": "MARK_READY_FOR_PUBLISHING" }
                """;

        mockMvc.perform(patch("/api/games/" + game.getId() + "/status")
                        .with(csrf())
                        .with(authentication(testHelper.createDeveloperAuthentication(developer)))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isNoContent());

        // assert DB state
        GameJpaEntity updated = testHelper.findGameById(game.getId());
        assertEquals(GameStatus.READY_FOR_PUBLISHING, updated.getStatus());
    }

    @Test
    void unauthenticatedUserCannotChangeStatus() throws Exception {
        String body = """
                { "action": "MARK_READY_FOR_PUBLISHING" }
                """;

        mockMvc.perform(patch("/api/games/" + game.getId() + "/status")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isUnauthorized());

        // status stays the same
        GameJpaEntity unchanged = testHelper.findGameById(game.getId());
        assertEquals(GameStatus.IN_DEVELOPMENT, unchanged.getStatus());
    }
}

