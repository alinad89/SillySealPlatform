package be.kdg.sillysealplatform.config;

import org.springframework.amqp.core.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQSetup {

    public static final String MAIN_EXCHANGE = "sillyseal.events";

    public static final String DEFAULT_GAME_APPROVED_QUEUE = "game.approved";

    @Bean
    public TopicExchange mainExchange() {
        return ExchangeBuilder.topicExchange(MAIN_EXCHANGE)
                .durable(true)
                .build();
    }

    @Bean
    public Queue gameApprovedQueue(
            @Value("${GAME_APPROVED_QUEUE:" + DEFAULT_GAME_APPROVED_QUEUE + "}") String queueName
    ) {
        return QueueBuilder.durable(queueName).build();
    }

    @Bean
    public Binding gameApprovedBinding(TopicExchange mainExchange, Queue gameApprovedQueue) {
        return BindingBuilder.bind(gameApprovedQueue)
                .to(mainExchange)
                .with("developer.game.backend.uploaded.v1");
    }
}
