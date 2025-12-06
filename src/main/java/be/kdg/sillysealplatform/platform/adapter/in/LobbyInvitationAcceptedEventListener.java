package be.kdg.sillysealplatform.platform.adapter.in;

import be.kdg.sillysealplatform.common.events.social.LobbyInvitationAcceptedEvent;
import be.kdg.sillysealplatform.platform.port.in.LobbyMembershipProjector;
import be.kdg.sillysealplatform.platform.port.in.command.ProjectPlayerJoinedLobbyCommand;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class LobbyInvitationAcceptedEventListener {
    private final LobbyMembershipProjector lobbyMembershipProjector;

    @EventListener
    public void on(LobbyInvitationAcceptedEvent event) {
        log.info("Lobby invitation accepted: receiver {} joining lobby {} created by sender {}",
                event.receiverId(), event.lobbyId(), event.senderId());

        lobbyMembershipProjector.project(new ProjectPlayerJoinedLobbyCommand(
                event.receiverId(),
                event.lobbyId(),
                event.senderId()
        ));

        log.info("Player {} successfully joined lobby {}", event.receiverId(), event.lobbyId());
    }
}
