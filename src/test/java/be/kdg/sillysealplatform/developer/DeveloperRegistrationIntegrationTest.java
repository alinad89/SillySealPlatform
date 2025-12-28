package be.kdg.sillysealplatform.developer;

import be.kdg.sillysealplatform.config.CustomPrincipal;
import be.kdg.sillysealplatform.config.TestConfig;
import be.kdg.sillysealplatform.developer.adapter.out.jpa.entity.DeveloperJpaEntity;
import be.kdg.sillysealplatform.developer.adapter.out.jpa.repository.DeveloperJpaRepository;
import be.kdg.sillysealplatform.support.TestHelper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.authentication;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Import(TestConfig.class)
class DeveloperRegistrationIntegrationTest {

    @Autowired MockMvc mockMvc;
    @Autowired TestHelper testHelper;
    @Autowired DeveloperJpaRepository developerRepository;

    private String email;
    private String name;
    private UUID developerId;

    @BeforeEach
    void setUp() {
        developerId = UUID.randomUUID();
        email = "newdev@test.com";
        name = "New Dev";
    }

    @AfterEach
    void tearDown() {
        testHelper.cleanUp();
    }

    @Test
    void shouldRegisterDeveloper() throws Exception {
        CustomPrincipal principal = new CustomPrincipal(
                developerId.toString(),
                Set.of("developer"),
                email,
                name
        );
        var authenticationToken = new UsernamePasswordAuthenticationToken(
                principal,
                null,
                List.of(new SimpleGrantedAuthority("developer"))
        );

        mockMvc.perform(post("/api/developers")
                        .with(csrf())
                        .with(authentication(authenticationToken)))
                .andExpect(status().isCreated());

        DeveloperJpaEntity saved = developerRepository.findByExternalReference(developerId.toString())
                .orElseThrow();
        assertEquals(email, saved.getEmail());
        assertEquals(name, saved.getName());
        assertEquals(developerId.toString(), saved.getExternalReference());
    }

    @Test
    void shouldReturnUnauthorizedWhenNotAuthenticated() throws Exception {
        mockMvc.perform(post("/api/developers")
                        .with(csrf()))
                .andExpect(status().isUnauthorized());

        assertTrue(developerRepository.findAll().isEmpty());
    }
}
