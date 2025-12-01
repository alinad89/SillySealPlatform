package be.kdg.sillysealplatform.support;

import org.springframework.security.test.context.support.TestExecutionEvent;
import org.springframework.security.test.context.support.WithMockUser;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * Custom security annotations for testing with predefined roles.
 * These annotations use @WithMockUser to simulate authenticated users.
 * <p>
 * Security is disabled by default in test configuration. To test with security enabled,
 * override the property in your test class:
 * <pre>
 * {@code @TestPropertySource(properties = {
 *     "spring.security.oauth2.resourceserver.jwt.issuer-uri=http://localhost:8180/realms/sillyseal"
 * })}
 * </pre>
 */
public class SecurityTestAnnotations {

    /**
     * Simulate authentication as a developer user.
     */
    @Retention(RetentionPolicy.RUNTIME)
    @WithMockUser(username = TestHelper.TEST_DEVELOPER_EMAIL, roles = {"DEVELOPER"})
    public @interface WithMockDeveloper {
    }

    /**
     * Simulate authentication as an admin user.
     */
    @Retention(RetentionPolicy.RUNTIME)
    @WithMockUser(username = TestHelper.TEST_ADMIN_EMAIL, roles = {"ADMIN"})
    public @interface WithMockAdmin {
    }

    /**
     * Simulate authentication as a player user.
     */
    @Retention(RetentionPolicy.RUNTIME)
    @WithMockUser(username = "player@test.com", roles = {"PLAYER"})
    public @interface WithMockPlayer {
    }
}
