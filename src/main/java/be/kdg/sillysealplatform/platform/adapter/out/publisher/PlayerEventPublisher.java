package be.kdg.sillysealplatform.platform.adapter.out.publisher;

import be.kdg.sillysealplatform.platform.domain.Player;
import be.kdg.sillysealplatform.platform.port.out.SavePlayerPort;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PlayerEventPublisher implements SavePlayerPort {

    private final ApplicationEventPublisher eventPublisher;

    @Override
    public Player save(Player player) {
        player.pullEvents().forEach(eventPublisher::publishEvent);
        System.out.println("EVENTS TO PUBLISH = " + player.pullEvents());
        return player;
    }
}
