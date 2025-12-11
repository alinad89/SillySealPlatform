package be.kdg.sillysealplatform.chessanticorruption.adapter.in.amqp;

import be.kdg.sillysealplatform.config.RabbitMQSetup;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.Map;
@Component
@RequiredArgsConstructor
@Slf4j
public class ChessTestQueueFanInListener {

    private final ExternalChessGameListener delegate;

    @RabbitListener(queues = RabbitMQSetup.DEFAULT_GAME_REGISTERED_QUEUE)
    public void onMessage(Map<String, Object> message) {
        log.debug("Fan-in listener received message on test.queue with keys {}", message.keySet());
        delegate.onMessage(message);
    }
}
