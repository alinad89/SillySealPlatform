package be.kdg.sillysealplatform.developer.adapters.out;

import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.domain.GameId;
import be.kdg.sillysealplatform.developer.ports.out.DeleteGamePort;
import be.kdg.sillysealplatform.developer.ports.out.SaveGamePort;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Order(2)
@Component
public class GameEventPublisher implements SaveGamePort, DeleteGamePort {
    private final ApplicationEventPublisher applicationEventPublisher;


    public GameEventPublisher(ApplicationEventPublisher applicationEventPublisher) {
        this.applicationEventPublisher = applicationEventPublisher;
    }

    @Override
    public Game save(Game game) {
        game.pullEvents().forEach(applicationEventPublisher::publishEvent);
        return game;
    }

    @Override
    public void delete(Game game) {
        game.pullEvents().forEach(applicationEventPublisher::publishEvent);
    }
}
