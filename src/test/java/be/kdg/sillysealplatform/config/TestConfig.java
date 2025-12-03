package be.kdg.sillysealplatform.config;

import be.kdg.sillysealplatform.developer.ports.out.IdentityRolePort;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;

@TestConfiguration
public class TestConfig {

    @Bean
    @Primary
    public IdentityRolePort mockIdentityRolePort() {
        return (userId, roleName) -> {

        };
    }
}
