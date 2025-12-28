package be.kdg.sillysealplatform.developer;

import be.kdg.sillysealplatform.developer.adapter.in.dto.request.CreateGameRequest;
import be.kdg.sillysealplatform.developer.adapter.out.jpa.entity.DeveloperJpaEntity;
import be.kdg.sillysealplatform.developer.adapter.out.jpa.entity.GameJpaEntity;
import be.kdg.sillysealplatform.developer.domain.GameStatus;
import be.kdg.sillysealplatform.developer.domain.GameTags;
import be.kdg.sillysealplatform.developer.port.out.media.FileStoragePort;
import be.kdg.sillysealplatform.developer.port.out.media.ImageStoragePort;
import be.kdg.sillysealplatform.support.TestHelper;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static org.hamcrest.Matchers.notNullValue;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.authentication;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@ActiveProfiles("test")
class GameRegistrationIntegrationTest {

    @Autowired MockMvc mockMvc;
    @Autowired ObjectMapper objectMapper;
    @Autowired TestHelper testHelper;

    @MockitoBean ImageStoragePort imageStoragePort;
    @MockitoBean FileStoragePort fileStoragePort;

    private DeveloperJpaEntity developer;

    private static final String MOCK_THUMBNAIL_URL = "https://cloudinary.com/thumbnail.png";
    private static final String MOCK_COVER_URL = "https://cloudinary.com/cover.png";
    private static final String MOCK_BACKEND_URL = "https://cloudinary.com/backend.zip";

    @BeforeEach
    void setUp() {
        developer = testHelper.createDeveloper();

        when(imageStoragePort.store(any(), anyString(), anyString(), anyLong()))
                .thenReturn(MOCK_THUMBNAIL_URL)
                .thenReturn(MOCK_COVER_URL);

        when(fileStoragePort.store(any(), anyString(), anyString(), anyLong()))
                .thenReturn(MOCK_BACKEND_URL);
    }

    @AfterEach
    void tearDown() {
        testHelper.cleanUp();
    }

    @Test
    void shouldRegisterGameWithUrl() throws Exception {
        CreateGameRequest metadata = new CreateGameRequest(
                "Awesome Game",
                "A really awesome game with great gameplay",
                "Follow the rules carefully",
                "Short description",
                List.of(GameTags.ACTION, GameTags.MULTIPLAYER),
                "1.0.0",
                "https://game-url.com/play",
                BigDecimal.valueOf(9.99)
        );

        String metadataJson = objectMapper.writeValueAsString(metadata);

        MockMultipartFile metadataFile = new MockMultipartFile(
                "metadata",
                "metadata.json",
                MediaType.APPLICATION_JSON_VALUE,
                metadataJson.getBytes()
        );
        MockMultipartFile thumbnail = new MockMultipartFile(
                "thumbnail",
                "thumbnail.png",
                MediaType.IMAGE_PNG_VALUE,
                "fake-image-data".getBytes()
        );
        MockMultipartFile coverImage = new MockMultipartFile(
                "coverImage",
                "cover.png",
                MediaType.IMAGE_PNG_VALUE,
                "fake-cover-data".getBytes()
        );

        var result = mockMvc.perform(multipart("/api/games")
                        .file(metadataFile)
                        .file(thumbnail)
                        .file(coverImage)
                        .with(csrf())
                        .with(authentication(testHelper.createDeveloperAuthentication(developer))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", notNullValue()))
                .andReturn();

        String responseBody = result.getResponse().getContentAsString();
        String gameId = objectMapper.readTree(responseBody).get("id").asText();

        GameJpaEntity savedGame = testHelper.findGameById(UUID.fromString(gameId));

        assertEquals("Awesome Game", savedGame.getName());
        assertEquals("A really awesome game with great gameplay", savedGame.getDescription());
        assertEquals("1.0.0", savedGame.getVersion());
        assertEquals(GameStatus.ONLINE, savedGame.getStatus());
        assertEquals(developer.getId(), savedGame.getDeveloperId());
        assertEquals("https://game-url.com/play", savedGame.getUrl());
        assertNull(savedGame.getBackendBundleUrl());
        assertEquals(MOCK_THUMBNAIL_URL, savedGame.getThumbnailUrl());
        assertEquals(MOCK_COVER_URL, savedGame.getCoverImageUrl());
        assertEquals(BigDecimal.valueOf(9.99), savedGame.getPrice());
    }

    @Test
    void shouldRegisterGameWithBackendFiles() throws Exception {
        CreateGameRequest metadata = new CreateGameRequest(
                "Backend Game",
                "Game with backend bundle",
                "Rules here",
                "Short",
                List.of(GameTags.SINGLEPLAYER),
                "1.0.0",
                null,
                BigDecimal.valueOf(4.5)
        );

        String metadataJson = objectMapper.writeValueAsString(metadata);

        MockMultipartFile metadataFile = new MockMultipartFile(
                "metadata", "", MediaType.APPLICATION_JSON_VALUE, metadataJson.getBytes()
        );
        MockMultipartFile thumbnail = new MockMultipartFile(
                "thumbnail", "thumbnail.png", MediaType.IMAGE_PNG_VALUE, "image".getBytes()
        );
        MockMultipartFile coverImage = new MockMultipartFile(
                "coverImage", "cover.png", MediaType.IMAGE_PNG_VALUE, "cover".getBytes()
        );
        MockMultipartFile backendFiles = new MockMultipartFile(
                "backendFiles", "backend.zip", "application/zip", "backend-bundle".getBytes()
        );

        mockMvc.perform(multipart("/api/games")
                        .file(metadataFile)
                        .file(thumbnail)
                        .file(coverImage)
                        .file(backendFiles)
                        .with(csrf())
                        .with(authentication(testHelper.createDeveloperAuthentication(developer))))
                .andExpect(status().isCreated());

        List<GameJpaEntity> games = testHelper.findGamesByDeveloperId(developer.getId());
        assertEquals(1, games.size());
        GameJpaEntity savedGame = games.get(0);
        assertEquals("Backend Game", savedGame.getName());
        assertNull(savedGame.getUrl());
        assertEquals(MOCK_BACKEND_URL, savedGame.getBackendBundleUrl());
        assertEquals(0, savedGame.getPrice().compareTo(BigDecimal.valueOf(4.5)));
    }

    @Test
    void shouldFailWhenBothUrlAndBackendFilesProvided() throws Exception {
        CreateGameRequest metadata = new CreateGameRequest(
                "Invalid", "Desc", "Rules", "Short",
                List.of(GameTags.ACTION), "1.0.0",
                "https://game-url.com/play",
                BigDecimal.TEN
        );

        MockMultipartFile metadataFile = new MockMultipartFile(
                "metadata", "", MediaType.APPLICATION_JSON_VALUE,
                objectMapper.writeValueAsString(metadata).getBytes()
        );
        MockMultipartFile thumbnail = new MockMultipartFile(
                "thumbnail", "thumb.png", MediaType.IMAGE_PNG_VALUE, "img".getBytes()
        );
        MockMultipartFile coverImage = new MockMultipartFile(
                "coverImage", "cover.png", MediaType.IMAGE_PNG_VALUE, "img".getBytes()
        );
        MockMultipartFile backendFiles = new MockMultipartFile(
                "backendFiles", "backend.zip", "application/zip", "bundle".getBytes()
        );

        mockMvc.perform(multipart("/api/games")
                        .file(metadataFile)
                        .file(thumbnail)
                        .file(coverImage)
                        .file(backendFiles)
                        .with(csrf())
                        .with(authentication(testHelper.createDeveloperAuthentication(developer))))
                .andExpect(status().isBadRequest());

        assertEquals(0, testHelper.findGamesByDeveloperId(developer.getId()).size());
    }

    @Test
    void shouldFailWhenNeitherUrlNorBackendFilesProvided() throws Exception {
        CreateGameRequest metadata = new CreateGameRequest(
                "Invalid", "Desc", "Rules", "Short",
                List.of(GameTags.ACTION), "1.0.0",
                null,
                BigDecimal.ONE
        );

        MockMultipartFile metadataFile = new MockMultipartFile(
                "metadata", "", MediaType.APPLICATION_JSON_VALUE,
                objectMapper.writeValueAsString(metadata).getBytes()
        );
        MockMultipartFile thumbnail = new MockMultipartFile(
                "thumbnail", "thumb.png", MediaType.IMAGE_PNG_VALUE, "img".getBytes()
        );
        MockMultipartFile coverImage = new MockMultipartFile(
                "coverImage", "cover.png", MediaType.IMAGE_PNG_VALUE, "img".getBytes()
        );

        mockMvc.perform(multipart("/api/games")
                        .file(metadataFile)
                        .file(thumbnail)
                        .file(coverImage)
                        .with(csrf())
                        .with(authentication(testHelper.createDeveloperAuthentication(developer))))
                .andExpect(status().isBadRequest());

        assertEquals(0, testHelper.findGamesByDeveloperId(developer.getId()).size());
    }

    @Test
    void shouldFailWhenNotAuthenticated() throws Exception {
        CreateGameRequest metadata = new CreateGameRequest(
                "Game", "Desc", "Rules", "Short",
                List.of(GameTags.ACTION), "1.0.0", "https://url.com",
                BigDecimal.valueOf(2.99)
        );

        MockMultipartFile metadataFile = new MockMultipartFile(
                "metadata", "", MediaType.APPLICATION_JSON_VALUE,
                objectMapper.writeValueAsString(metadata).getBytes()
        );
        MockMultipartFile thumbnail = new MockMultipartFile(
                "thumbnail", "thumb.png", MediaType.IMAGE_PNG_VALUE, "img".getBytes()
        );
        MockMultipartFile coverImage = new MockMultipartFile(
                "coverImage", "cover.png", MediaType.IMAGE_PNG_VALUE, "img".getBytes()
        );

        mockMvc.perform(multipart("/api/games")
                        .file(metadataFile)
                        .file(thumbnail)
                        .file(coverImage)
                        .with(csrf()))
                .andExpect(status().isUnauthorized());
    }
}
