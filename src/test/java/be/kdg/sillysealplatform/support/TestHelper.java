package be.kdg.sillysealplatform.support;

import be.kdg.sillysealplatform.config.CustomPrincipal;
import be.kdg.sillysealplatform.developer.adapter.out.jpa.entity.AdministratorJpaEntity;
import be.kdg.sillysealplatform.developer.adapter.out.jpa.entity.DeveloperJpaEntity;
import be.kdg.sillysealplatform.developer.adapter.out.jpa.entity.GameJpaEntity;
import be.kdg.sillysealplatform.developer.adapter.out.jpa.repository.AdminJpaRepository;
import be.kdg.sillysealplatform.developer.adapter.out.jpa.repository.DeveloperJpaRepository;
import be.kdg.sillysealplatform.developer.adapter.out.jpa.repository.GameJpaRepository;
import be.kdg.sillysealplatform.developer.domain.GameStatus;
import be.kdg.sillysealplatform.developer.domain.GameTags;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionTemplate;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Component
@Profile("test")
@RequiredArgsConstructor
public class TestHelper {

    private final DeveloperJpaRepository developerRepository;
    private final GameJpaRepository gameRepository;
    private final AdminJpaRepository adminRepository;
    private final TransactionTemplate transactionTemplate;

    public static final String TEST_DEVELOPER_EMAIL = "developer@test.com";
    public static final String TEST_ADMIN_EMAIL = "admin@test.com";
    public static final String TEST_DEVELOPER_NAME = "Test Developer";
    public static final String TEST_ADMIN_NAME = "Test Admin";

    public DeveloperJpaEntity createDeveloper() {
        return createDeveloper(TEST_DEVELOPER_NAME, TEST_DEVELOPER_EMAIL);
    }

    public DeveloperJpaEntity createDeveloper(String name, String email) {
        DeveloperJpaEntity developer = new DeveloperJpaEntity(
                UUID.randomUUID(),
                name,
                email,
                UUID.randomUUID().toString(),
                UUID.randomUUID()
        );
        return developerRepository.saveAndFlush(developer);
    }

    public AdministratorJpaEntity createAdmin() {
        // ⚠ You *don't* have a name field in AdministratorJpaEntity,
        // so just adapt to (UUID id, String email, String sub)
        AdministratorJpaEntity admin = new AdministratorJpaEntity(
                UUID.randomUUID(),
                TEST_ADMIN_EMAIL,
                "test-sub"
        );
        return adminRepository.saveAndFlush(admin);
    }

    public GameJpaEntity createGame(UUID developerId, String name) {
        return createGame(developerId, name, "Test game description", GameStatus.IN_DEVELOPMENT);
    }

    public GameJpaEntity createGame(UUID developerId, String name, String description, GameStatus status) {
        GameJpaEntity game = new GameJpaEntity(
                UUID.randomUUID(),
                developerId,
                UUID.randomUUID(),
                BigDecimal.ZERO,
                name,
                description,
                "Game rules",
                "Short description",
                "1.0.0",
                new ArrayList<GameTags>(),
                null,
                new ArrayList<>(),
                "https://example.com/thumb.png",
                "https://example.com/cover.png",
                status,
                LocalDateTime.now(),
                LocalDateTime.now(),
                null
        );
        return gameRepository.saveAndFlush(game);
    }

    public GameJpaEntity findGameById(UUID id) {
        return gameRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Game with ID " + id + " not found"));
    }

    public List<GameJpaEntity> findGamesByDeveloperId(UUID developerId) {
        return gameRepository.findByDeveloperId(developerId);
    }

    public UsernamePasswordAuthenticationToken createDeveloperAuthentication(DeveloperJpaEntity developer) {
        CustomPrincipal principal = new CustomPrincipal(
                developer.getId().toString(),
                Set.of("developer"),
                developer.getEmail(),
                developer.getName()
        );

        return new UsernamePasswordAuthenticationToken(
                principal,
                null,
                List.of(new SimpleGrantedAuthority("ROLE_DEVELOPER"))
        );
    }

    public Authentication createAdminAuthentication(AdministratorJpaEntity admin) {
        CustomPrincipal principal = new CustomPrincipal(
                admin.getId().toString(),
                Set.of("admin"),
                admin.getEmail(),
                admin.getSub()
        );

        return new UsernamePasswordAuthenticationToken(
                principal,
                null,
                List.of(new SimpleGrantedAuthority("ROLE_ADMIN"))
        );
    }

    public void cleanUp() {
        transactionTemplate.executeWithoutResult(status -> {
            gameRepository.deleteAll();
            developerRepository.deleteAll();
            adminRepository.deleteAll();
        });
    }
}
