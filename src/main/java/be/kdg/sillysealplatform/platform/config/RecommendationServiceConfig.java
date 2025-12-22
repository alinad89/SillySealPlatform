package be.kdg.sillysealplatform.platform.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RecommendationServiceConfig {

    @Bean
    public RestClient recommendationServiceClient(
            @Value("${recommendation.service.url}") String recommendationServiceUrl) {
        return RestClient.builder()
                .baseUrl(recommendationServiceUrl)
                .build();
    }
}
