package be.kdg.sillysealplatform.chessanticorruption.config;

import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.CachingConnectionFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChessAclRabbitConnectionConfig {

    @Bean
    public ConnectionFactory chessConnectionFactory(
            @Value("${chess.rabbitmq.host}") String host,
            @Value("${chess.rabbitmq.port}") int port,
            @Value("${chess.rabbitmq.username}") String username,
            @Value("${chess.rabbitmq.password}") String password,
            @Value("${chess.rabbitmq.virtual-host:/}") String virtualHost
    ) {
        CachingConnectionFactory factory = new CachingConnectionFactory();
        factory.setHost(host);
        factory.setPort(port);
        factory.setUsername(username);
        factory.setPassword(password);
        factory.setVirtualHost(virtualHost);
        return factory;
    }

    @Bean
    public SimpleRabbitListenerContainerFactory chessListenerContainerFactory(
            ConnectionFactory chessConnectionFactory
    ) {
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(chessConnectionFactory);
        return factory;
    }

    @Bean
    public RabbitTemplate chessRabbitTemplate(ConnectionFactory chessConnectionFactory) {
        return new RabbitTemplate(chessConnectionFactory);
    }
}
