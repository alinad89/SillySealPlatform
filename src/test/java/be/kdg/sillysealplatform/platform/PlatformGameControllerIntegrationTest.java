package be.kdg.sillysealplatform.platform;

import be.kdg.sillysealplatform.platform.adapter.out.entity.GameProjectionJpaEntity;
import be.kdg.sillysealplatform.platform.adapter.out.repository.GameProjectionJpaRepository;
import be.kdg.sillysealplatform.platform.domain.enums.GameTags;
import be.kdg.sillysealplatform.support.TestHelper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.support.TransactionTemplate;

import java.math.BigDecimal;
import java.util.*;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.notNullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@ActiveProfiles("test")
class PlatformGameControllerIntegrationTest {

    @Autowired MockMvc mockMvc;
    @Autowired TestHelper testHelper;
    @Autowired GameProjectionJpaRepository gameProjectionJpaRepository;
    @Autowired TransactionTemplate transactionTemplate;

    @AfterEach
    void tearDown() {
        transactionTemplate.executeWithoutResult(status -> gameProjectionJpaRepository.deleteAll());
        testHelper.cleanUp();
    }

    @Test
    void shouldListGamesWithSearchAndTagFilter() throws Exception {
        var matchingGame = seedGame("Space Race", "Fast paced racing", List.of(GameTags.RACING));
        seedGame("Puzzle Quest", "Mind games", List.of());

        mockMvc.perform(get("/api/platform/games")
                        .param("searchQuery", "space")
                        .param("filterBy", "RACING")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].id").value(matchingGame.getId().toString()))
                .andExpect(jsonPath("$[0].name").value("Space Race"))
                .andExpect(jsonPath("$[0].tags", hasSize(1)));
    }

    @Test
    void shouldReturnNoContentWhenNoGamesMatchFilters() throws Exception {
        seedGame("Another Game", "Some description", List.of(GameTags.RACING));

        mockMvc.perform(get("/api/platform/games")
                        .param("searchQuery", "missing")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent());
    }

    @Test
    void shouldGetGameById() throws Exception {
        var achievement = new GameProjectionJpaEntity.ProjectionAchievementEmbeddable(
                UUID.randomUUID(),
                "Champion",
                "https://example.com/icon.png",
                "Win a race"
        );
        var game = seedGame("Space Race", "Fast paced racing", List.of(GameTags.RACING), List.of(achievement));

        mockMvc.perform(get("/api/platform/games/" + game.getId())
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(game.getId().toString()))
                .andExpect(jsonPath("$.name").value("Space Race"))
                .andExpect(jsonPath("$.achievements", hasSize(1)))
                .andExpect(jsonPath("$.achievements[0].id", notNullValue()))
                .andExpect(jsonPath("$.achievements[0].name").value("Champion"));
    }

    @Test
    void shouldReturnErrorWhenGameNotFound() throws Exception {
        mockMvc.perform(get("/api/platform/games/" + UUID.randomUUID())
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isInternalServerError());
    }

    private GameProjectionJpaEntity seedGame(String name, String description, List<GameTags> tags) {
        return seedGame(name, description, tags, List.of());
    }

    private GameProjectionJpaEntity seedGame(String name, String description, List<GameTags> tags,
                                             List<GameProjectionJpaEntity.ProjectionAchievementEmbeddable> achievements) {
        UUID id = UUID.randomUUID();
        GameProjectionJpaEntity entity = new GameProjectionJpaEntity(
                id,
                id.toString(),
                name,
                description,
                "Rules",
                "Short description",
                "1.0.0",
                BigDecimal.ZERO,
                new HashSet<>(tags),
                "https://example.com/play",
                "https://example.com/thumb.png",
                "https://example.com/cover.png",
                false,
                new HashSet<>(achievements)
        );
        return gameProjectionJpaRepository.saveAndFlush(entity);
    }
}
