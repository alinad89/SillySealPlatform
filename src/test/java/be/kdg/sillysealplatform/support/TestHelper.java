package be.kdg.sillysealplatform.support;

import be.kdg.sillysealplatform.developer.adapters.out.entity.AdministratorJpaEntity;
import be.kdg.sillysealplatform.developer.adapters.out.entity.DeveloperJpaEntity;
import be.kdg.sillysealplatform.developer.adapters.out.entity.GameJpaEntity;
import be.kdg.sillysealplatform.developer.adapters.out.entity.embeddable.AchievementJpaEntity;
import be.kdg.sillysealplatform.developer.adapters.out.repository.AdminJpaRepository;
import be.kdg.sillysealplatform.developer.adapters.out.repository.DeveloperJpaRepository;
import be.kdg.sillysealplatform.developer.adapters.out.repository.GameJpaRepository;
import be.kdg.sillysealplatform.developer.domain.GameStatus;
import be.kdg.sillysealplatform.developer.domain.GameTags;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionTemplate;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Test helper component for creating and managing test data in integration tests.
 * Provides methods to create developers, games, achievements, and admins.
 * Also handles cleanup of test data.
 */
@Component
@Profile("test")
@RequiredArgsConstructor
public class TestHelper {

    private final DeveloperJpaRepository developerRepository;
    private final GameJpaRepository gameRepository;
    private final AdminJpaRepository adminRepository;
    private final TransactionTemplate transactionTemplate;

    // Common test constants
    public static final String TEST_DEVELOPER_EMAIL = "developer@test.com";
    public static final String TEST_ADMIN_EMAIL = "admin@test.com";
    public static final String TEST_DEVELOPER_NAME = "Test Developer";
    public static final String TEST_ADMIN_NAME = "Test Admin";

    /**
     * Create a developer with default test values.
     */
    @Transactional
    public DeveloperJpaEntity createDeveloper() {
        return createDeveloper(TEST_DEVELOPER_NAME, TEST_DEVELOPER_EMAIL);
    }

    /**
     * Create a developer with specified name and email.
     */
    @Transactional
    public DeveloperJpaEntity createDeveloper(String name, String email) {
        DeveloperJpaEntity developer = new DeveloperJpaEntity(
                UUID.randomUUID(),
                name,
                email
        );
        return developerRepository.saveAndFlush(developer);
    }

    /**
     */
    @Transactional
    public AdministratorJpaEntity createAdmin() {
        return createAdmin(TEST_ADMIN_NAME, TEST_ADMIN_EMAIL);
    }

    /**
     * Create an admin with specified name and email.
     */
    @Transactional
    public AdministratorJpaEntity createAdmin(String name, String email) {
        AdministratorJpaEntity admin = new AdministratorJpaEntity(
                UUID.randomUUID(),
                name,
                email
        );
        return adminRepository.saveAndFlush(admin);
    }

    /**
     * Create a game with minimal required fields.
     */
    @Transactional
    public GameJpaEntity createGame(UUID developerId, String name) {
        return createGame(developerId, name, "Test game description", GameStatus.IN_DEVELOPMENT);
    }

    /**
     * Create a game with full details.
     */
    @Transactional
    public GameJpaEntity createGame(UUID developerId, String name, String description, GameStatus status) {
        GameJpaEntity game = new GameJpaEntity(
                UUID.randomUUID(),
                developerId,
                name,
                description,
                "Game rules",
                "Short description",
                "1.0.0",
                new ArrayList<>(),
                null, // URL
                new ArrayList<>(),
                "https://example.com/thumbnail.png",
                "https://example.com/cover.png",
                status,
                LocalDateTime.now(),
                LocalDateTime.now(),
                null // backendBundleUrl
        );
        return gameRepository.saveAndFlush(game);
    }

    /**
     * Create a game with tags.
     */
    @Transactional
    public GameJpaEntity createGameWithTags(UUID developerId, String name, List<GameTags> tags) {
        GameJpaEntity game = new GameJpaEntity(
                UUID.randomUUID(),
                developerId,
                name,
                "Description",
                "Rules",
                "Short",
                "1.0.0",
                tags,
                null,
                new ArrayList<>(),
                "https://example.com/thumbnail.png",
                "https://example.com/cover.png",
                GameStatus.IN_DEVELOPMENT,
                LocalDateTime.now(),
                LocalDateTime.now(),
                null
        );
        return gameRepository.saveAndFlush(game);
    }

    /**
     * Create an achievement for a specific game.
     */
    @Transactional
    public AchievementJpaEntity createAchievement(GameJpaEntity game, String name, String instructions) {
        return createAchievement(game, name, instructions, "https://example.com/achievement.png");
    }

    /**
     * Create an achievement with full details.
     */
    @Transactional
    public AchievementJpaEntity createAchievement(GameJpaEntity game, String name, String instructions, String iconUrl) {
        AchievementJpaEntity achievement = new AchievementJpaEntity(
                UUID.randomUUID(),
                game,
                name,
                instructions,
                iconUrl
        );
        // Note: You'll need to save this through the game entity or a separate repository if available
        game.getAchievements().add(achievement);
        gameRepository.saveAndFlush(game);
        return achievement;
    }

    /**
     * Find a developer by email.
     */
    public DeveloperJpaEntity findDeveloperByEmail(String email) {
        return developerRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Developer with email " + email + " not found"));
    }

    /**
     * Find a developer by ID.
     */
    public DeveloperJpaEntity findDeveloperById(UUID id) {
        return developerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Developer with ID " + id + " not found"));
    }

    /**
     * Find a game by ID.
     */
    public GameJpaEntity findGameById(UUID id) {
        return gameRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Game with ID " + id + " not found"));
    }

    /**
     * Find all games by developer ID.
     */
    public List<GameJpaEntity> findGamesByDeveloperId(UUID developerId) {
        return gameRepository.findByDeveloperId(developerId);
    }

    /**
     * Generate a unique test email.
     */
    public String uniqueEmail(String prefix) {
        return prefix + "." + UUID.randomUUID().toString().substring(0, 8) + "@test.com";
    }

    /**
     * Generate a unique test name.
     */
    public String uniqueName(String prefix) {
        return prefix + " " + UUID.randomUUID().toString().substring(0, 8);
    }


    @Transactional
    public void cleanUp() {
        transactionTemplate.executeWithoutResult(status -> {
            // Delete in order: achievements (cascade from games), games, then users
            gameRepository.deleteAll();
            developerRepository.deleteAll();
            adminRepository.deleteAll();
        });
    }
}
