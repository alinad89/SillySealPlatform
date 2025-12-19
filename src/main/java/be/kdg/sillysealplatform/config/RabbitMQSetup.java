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
    public static final String USER_MESSAGE_SENT_QUEUE = "user.message.sent";
    public static final String CHATBOT_MESSAGE_SENT_QUEUE = "chatbot.message.sent";
    public static final String PLATFORM_INFO_SENT_QUEUE = "platform.info.sent";
    public static final String GAME_PUBLISHED_QUEUE = "game.published";
    // ---

    // Platform BC
    public static final String GAME_STARTED_QUEUE = "game.started";
    public static final String GAME_ENDED_QUEUE = "game.ended";
    public static final String LOBBY_READY_PVP_QUEUE = "lobby.ready.pvp";
    public static final String LOBBY_READY_PVE_QUEUE = "lobby.ready.pve";

    public static final String ACHIEVEMENT_UNLOCKED_QUEUE = "achievement.unlocked";

    // ---

    // === CHESS STUFF ===
    public static final String DEFAULT_CHESS_GAME_EXCHANGE = "gameExchange";
    // Chess game README exposes a test queue bound to all routing keys
    public static final String DEFAULT_GAME_REGISTERED_QUEUE = "test.queue";
    public static final String GAME_REGISTERED_ROUTING_KEY = "game.registered";

    public static final String DEFAULT_CHESS_GAME_EVENTS_QUEUE = "chess.acl.game.events";
    // Chess game uses routing keys: game.created, game.player.names.updated, game.ended
    // Use game.# to match all game-related events (# matches zero or more words)

    // === CHESS STUFF ===
    // Chess game README exposes a test queue bound to all routing keys
    public static final String DEFAULT_CHESS_GAME_QUEUE = "test.queue";

    // Chess game uses routing keys: game.created, game.player.names.updated, game.ended
    // Use game.# to match all game-related events (# matches zero or more words)
    public static final String GAME_EVENTS_ROUTING_KEY = "game.#";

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
    public Queue userMessageSentQueue() {
        return QueueBuilder.durable(USER_MESSAGE_SENT_QUEUE).build();
    }

    @Bean
    public Queue chatbotMessageSentQueue() {
        return QueueBuilder.durable(CHATBOT_MESSAGE_SENT_QUEUE).build();
    }

    @Bean
    public Queue platformInfoSentQueue() {
        return QueueBuilder.durable(PLATFORM_INFO_SENT_QUEUE).build();
    }

    @Bean
    public Queue gamePublishedQueue() {
        return QueueBuilder.durable(GAME_PUBLISHED_QUEUE).build();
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
    public Binding userMessageSentBinding(TopicExchange mainExchange, Queue userMessageSentQueue) {
        return BindingBuilder.bind(userMessageSentQueue)
                .to(mainExchange)
                .with("chatbot.user.message.sent.v1");
    }

    @Bean
    public Binding chatbotMessageSentBinding(TopicExchange mainExchange, Queue chatbotMessageSentQueue) {
        return BindingBuilder.bind(chatbotMessageSentQueue)
                .to(mainExchange)
                .with("chatbot.chatbot.message.sent.v1");
    }

    @Bean
    public Binding platformInfoSentBinding(TopicExchange mainExchange, Queue platformInfoSentQueue) {
        return BindingBuilder.bind(platformInfoSentQueue)
                .to(mainExchange)
                .with("chatbot.platform.info.sent.v1");
    }

    @Bean
    public Binding gamePublishedBinding(TopicExchange mainExchange, Queue gamePublishedQueue) {
        return BindingBuilder.bind(gamePublishedQueue)
                .to(mainExchange)
                .with("platform.game.published.v1");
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

    // ===== CHESS GAME ===== //
    // The chess game exposes a TopicExchange called "gameExchange"
    // We don't create it, we just declare it to ensure it exists





    // ===== CHESS GAME ===== //
    // The chess game exposes a TopicExchange called "gameExchange"
    // We don't create it, we just declare it to ensure it exists
    @Bean
    public TopicExchange chessGameExchange(
    ) {
        return ExchangeBuilder.topicExchange(DEFAULT_CHESS_GAME_EXCHANGE)
                .durable(true)
                .build();
    }

    // test.queue is provided by the chess game and binds to all messages (#)
    // We can use it, but it receives ALL chess game messages
    @Bean
    public Queue chessGameRegisteredQueue(
    ) {
        return QueueBuilder.durable(DEFAULT_CHESS_GAME_QUEUE).build();
    }

    // We create our own dedicated queue for game lifecycle events
    // This queue only receives game.created, game.ended, game.player.names.updated
    @Bean
    public Queue chessGameEventsQueue(
    ) {
        return QueueBuilder.durable(DEFAULT_CHESS_GAME_EVENTS_QUEUE).build();
    }

    // Bind to game.created
    @Bean
    public Binding chessGameCreatedBinding(TopicExchange chessGameExchange, Queue chessGameEventsQueue) {
        return BindingBuilder.bind(chessGameEventsQueue)
                .to(chessGameExchange)
                .with("game.created");
    }

    // Bind to game.player.names.updated
    @Bean
    public Binding chessGameUpdatedBinding(TopicExchange chessGameExchange, Queue chessGameEventsQueue) {
        return BindingBuilder.bind(chessGameEventsQueue)
                .to(chessGameExchange)
                .with("game.player.names.updated");
    }

    // Bind to game.ended
    @Bean
    public Binding chessGameEndedBinding(TopicExchange chessGameExchange, Queue chessGameEventsQueue) {
        return BindingBuilder.bind(chessGameEventsQueue)
                .to(chessGameExchange)
                .with("game.ended");
    }

    // Fallback wildcard to ensure we receive any future chess game routing keys (e.g., game.players.updated, game.ended variants)
    @Bean
    public Binding chessGameWildcardBinding(TopicExchange chessGameExchange, Queue chessGameEventsQueue) {
        return BindingBuilder.bind(chessGameEventsQueue)
                .to(chessGameExchange)
                .with("game.#");
    }

    @Bean
    public Binding achievementUnlockedBinding(TopicExchange mainExchange, Queue achievementUnlockedQueue) {
        return BindingBuilder.bind(achievementUnlockedQueue)
                .to(mainExchange)
                .with("platform.achievement.unlocked.v1");
    }

}
