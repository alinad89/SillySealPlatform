package be.kdg.sillysealplatform;

import be.kdg.sillysealplatform.config.DotEnvInitializer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.modulith.Modulith;

@Modulith
public class SillySealPlatformApplication {

    public static void main(String[] args) {
        new SpringApplicationBuilder(
                SillySealPlatformApplication.class
        ).initializers(
                new DotEnvInitializer()
        ).run(args);
    }
}
