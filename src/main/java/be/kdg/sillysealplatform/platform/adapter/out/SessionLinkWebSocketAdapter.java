package be.kdg.sillysealplatform.platform.adapter.out;

import be.kdg.sillysealplatform.platform.domain.LobbyMembership;
import be.kdg.sillysealplatform.platform.port.out.SaveLobbyMembershipPort;
import be.kdg.sillysealplatform.platform.port.out.SendSessionLinkPort;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
@RequiredArgsConstructor
public class SessionLinkWebSocketAdapter implements SendSessionLinkPort {

    private final SimpMessagingTemplate messagingTemplate;

    @Override
    public void sendSessionLink(LobbyMembership membership) {
        var link = membership.getSession();

        var destination = "/topic/game-sessions/%s".formatted(membership.getLobby().getId().id());
        messagingTemplate.convertAndSend(destination, link);
    }

    @Override
    public void sendFinishSessionSignal(LobbyMembership membership) {
        var destination = "/topic/game-sessions/%s/finished".formatted(membership.getLobby().getId().id());
        messagingTemplate.convertAndSend(destination, membership.getLobby().getId().id());
    }
}
