package be.kdg.sillysealplatform.social.adapter.out;

import be.kdg.sillysealplatform.social.domain.LobbyInvitation;
import be.kdg.sillysealplatform.social.port.out.lobbyInvitation.SaveLobbyInvitationPort;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Order(2)
@Component
@RequiredArgsConstructor
public class LobbyInvitationEventPublisher implements SaveLobbyInvitationPort {
    private final ApplicationEventPublisher applicationEventPublisher;

    @Override
    public LobbyInvitation save(LobbyInvitation lobbyInvitation) {
        lobbyInvitation.pullEvents().forEach(applicationEventPublisher::publishEvent);
        return lobbyInvitation;
    }
}
