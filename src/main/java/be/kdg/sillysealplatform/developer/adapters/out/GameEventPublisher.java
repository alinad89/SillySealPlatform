package be.kdg.sillysealplatform.developer.adapters.out;

import be.kdg.sillysealplatform.developer.domain.Administrator;
import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.domain.ports.out.SaveGamePort;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class GameEventPublisher implements SaveGamePort {
    private final ApplicationEventPublisher applicationEventPublisher;


    public GameEventPublisher(ApplicationEventPublisher applicationEventPublisher) {
        this.applicationEventPublisher = applicationEventPublisher;
    }

    @Override
    public Game save(Game game) {
        game.pullEvents().forEach(applicationEventPublisher::publishEvent);
        return game;
    }
}
