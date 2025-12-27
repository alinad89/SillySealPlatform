package be.kdg.sillysealplatform.platform.adapter.out.publisher;

import be.kdg.sillysealplatform.platform.domain.lobby.LobbyMembership;
import be.kdg.sillysealplatform.platform.port.out.SaveLobbyMembershipPort;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Order(2)
@Component
@RequiredArgsConstructor
public class LobbyMembershipEventPublisher implements SaveLobbyMembershipPort {

    private final ApplicationEventPublisher eventPublisher;

    @Override
    public LobbyMembership save(LobbyMembership lobbyMembership) {
        lobbyMembership.pullEvents().forEach(eventPublisher::publishEvent);
        return lobbyMembership;
    }
}
