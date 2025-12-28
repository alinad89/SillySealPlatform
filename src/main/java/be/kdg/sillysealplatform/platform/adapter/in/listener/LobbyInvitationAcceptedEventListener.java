package be.kdg.sillysealplatform.platform.adapter.in.listener;

import be.kdg.sillysealplatform.common.events.social.LobbyInvitationAcceptedEvent;
import be.kdg.sillysealplatform.platform.port.in.projector.LobbyInvitationAcceptedProjector;
import be.kdg.sillysealplatform.platform.port.in.dto.command.ProjectLobbyInvitationAcceptedCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LobbyInvitationAcceptedEventListener {

    private final LobbyInvitationAcceptedProjector lobbyInvitationAcceptedProjector;

    @EventListener
    public void on(LobbyInvitationAcceptedEvent event) {
        var command = new ProjectLobbyInvitationAcceptedCommand(
                event.invitationId(),
                event.senderId(),
                event.receiverId(),
                event.lobbyId()
        );

        lobbyInvitationAcceptedProjector.project(command);
    }
}
