package be.kdg.sillysealplatform.chatbot.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.RestClient;

@Configuration
public class RagServiceConfig {

    @Bean
    public RestClient ragServiceClient(@Value("${rag.service.url}") String ragServiceUrl) {
        return RestClient.builder()
                .baseUrl(ragServiceUrl)
                .build();
    }

    @Bean
    public RestTemplate ragServiceRestTemplate(RestTemplateBuilder builder,
                                               @Value("${rag.service.url}") String ragServiceUrl) {
        return builder.rootUri(ragServiceUrl).build();
    }
}
