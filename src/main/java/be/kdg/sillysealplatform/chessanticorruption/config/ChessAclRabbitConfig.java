package be.kdg.sillysealplatform.chessanticorruption.config;

import org.springframework.amqp.core.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChessAclRabbitConfig {

    public static final String DEFAULT_CHESS_GAME_EXCHANGE = "gameExchange";
    public static final String DEFAULT_GAME_REGISTERED_QUEUE = "chess.acl.game.registered";
    public static final String GAME_REGISTERED_ROUTING_KEY = "game.registered";

    @Bean
    public TopicExchange chessGameExchange(
            @Value("${CHESS_GAME_EXCHANGE:" + DEFAULT_CHESS_GAME_EXCHANGE + "}") String exchangeName
    ) {
        return ExchangeBuilder.topicExchange(exchangeName).durable(true).build();
    }

    @Bean
    public Queue chessGameRegisteredQueue(
            @Value("${CHESS_GAME_REGISTERED_QUEUE:" + DEFAULT_GAME_REGISTERED_QUEUE + "}") String queueName
    ) {
        return QueueBuilder.durable(queueName).build();
    }

    @Bean
    public Binding chessGameRegisteredBinding(TopicExchange chessGameExchange, Queue chessGameRegisteredQueue) {
        return BindingBuilder.bind(chessGameRegisteredQueue)
                .to(chessGameExchange)
                .with(GAME_REGISTERED_ROUTING_KEY);
    }
}
