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

    // Platform BC
    public static final String GAME_STARTED_QUEUE = "game.started";
    public static final String GAME_ENDED_QUEUE = "game.ended";
    public static final String LOBBY_READY_PVP_QUEUE = "lobby.ready.pvp";
    public static final String LOBBY_READY_PVE_QUEUE = "lobby.ready.pve";
    public static final String ACHIEVEMENT_UNLOCKED_QUEUE = "achievement.unlocked";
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
    public Queue gameStartedQueue() {
        return QueueBuilder.durable(GAME_STARTED_QUEUE).build();
    }

    @Bean
    public Queue gameEndedQueue() {
        return QueueBuilder.durable(GAME_ENDED_QUEUE).build();
    }

    @Bean
    public Queue lobbyReadyPvpQueue() {
        return QueueBuilder.durable(LOBBY_READY_PVP_QUEUE).build();
    }

    @Bean
    public Queue lobbyReadyPveQueue() {
        return QueueBuilder.durable(LOBBY_READY_PVE_QUEUE).build();
    }

    @Bean
    public Binding gameApprovedBinding(TopicExchange mainExchange, Queue gameApprovedQueue) {
        return BindingBuilder.bind(gameApprovedQueue)
                .to(mainExchange)
                .with("developer.game.backend.uploaded.v1");
    }
    @Bean
    public Queue achievementUnlockedQueue() {
        return QueueBuilder.durable(ACHIEVEMENT_UNLOCKED_QUEUE).build();
    }



    @Bean
    public Binding chatbotMessageSentBinding(TopicExchange mainExchange, Queue chatbotMessageSentQueue) {
        return BindingBuilder.bind(chatbotMessageSentQueue)
                .to(mainExchange)
                .with("chatbot.chatbot.message.sent.v1");
    }

    @Bean
    public Binding gameStartedBinding(TopicExchange mainExchange, Queue gameStartedQueue) {
        return BindingBuilder.bind(gameStartedQueue)
                .to(mainExchange)
                .with("sdk.game.started.v1");
    }

    @Bean
    public Binding gameEndedBinding(TopicExchange mainExchange, Queue gameEndedQueue) {
        return BindingBuilder.bind(gameEndedQueue)
                .to(mainExchange)
                .with("sdk.game.ended.v1");
    }

    @Bean
    public Binding lobbyReadyPvpBinding(TopicExchange mainExchange, Queue lobbyReadyPvpQueue) {
        return BindingBuilder.bind(lobbyReadyPvpQueue)
                .to(mainExchange)
                .with("platform.lobby.ready.pvp.v1");
    }

    @Bean
    public Binding lobbyReadyPveBinding(TopicExchange mainExchange, Queue lobbyReadyPveQueue) {
        return BindingBuilder.bind(lobbyReadyPveQueue)
                .to(mainExchange)
                .with("platform.lobby.ready.pve.v1");
    }

    @Bean
    public Binding achievementUnlockedBinding(TopicExchange mainExchange, Queue achievementUnlockedQueue) {
        return BindingBuilder.bind(achievementUnlockedQueue)
                .to(mainExchange)
                .with("platform.achievement.unlocked.v1");
    }

}
