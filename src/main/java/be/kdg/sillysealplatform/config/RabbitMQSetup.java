package be.kdg.sillysealplatform.config;

import org.springframework.amqp.core.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQSetup {

    public static final String MAIN_EXCHANGE = "sillyseal.events";

    public static final String DEFAULT_GAME_APPROVED_QUEUE = "game.approved";

    // Chatbot BC
    public static final String CHATBOT_MESSAGE_SENT_QUEUE = "chatbot.message.sent";
    // ---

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
    public Queue chatbotMessageSentQueue() {
        return QueueBuilder.durable(CHATBOT_MESSAGE_SENT_QUEUE).build();
    }

    @Bean
    public Binding gameApprovedBinding(TopicExchange mainExchange, Queue gameApprovedQueue) {
        return BindingBuilder.bind(gameApprovedQueue)
                .to(mainExchange)
                .with("developer.game.backend.uploaded.v1");
    }


    @Bean
    public Binding chatbotMessageSentBinding(TopicExchange mainExchange, Queue chatbotMessageSentQueue) {
        return BindingBuilder.bind(chatbotMessageSentQueue)
                .to(mainExchange)
                .with("chatbot.chatbot.message.sent.v1");
    }

}
