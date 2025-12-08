package be.kdg.sillysealplatform.platform.adapter.in.listener;

import be.kdg.sillysealplatform.common.events.social.LobbyInvitationAcceptedEvent;
import be.kdg.sillysealplatform.platform.domain.value.LobbyId;
import be.kdg.sillysealplatform.platform.domain.value.PlayerId;
import be.kdg.sillysealplatform.platform.port.out.LoadLobbyMembershipPort;
import be.kdg.sillysealplatform.platform.port.out.SaveLobbyMembershipPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.List;

// TODO: use a projector
@Component
@RequiredArgsConstructor
@Slf4j
public class LobbyInvitationAcceptedEventListener {

    private final LoadLobbyMembershipPort loadLobbyMembershipPort;
    private final List<SaveLobbyMembershipPort> saveLobbyMembershipPorts;

    @EventListener
    public void on(LobbyInvitationAcceptedEvent event) {
        log.info("Handling LobbyInvitationAcceptedEvent - lobbyId: {}, senderId: {}, receiverId: {}",
                event.lobbyId(), event.senderId(), event.receiverId());

        try {
            // Load the lobby membership of the sender (lobby owner)
            var lobbyId = new LobbyId(event.lobbyId());
            var senderMembership = loadLobbyMembershipPort.loadByLobbyId(lobbyId);

            // Load the lobby membership of the receiver (joining player)
            var receiverPlayerId = new PlayerId(event.receiverId());
            var receiverMembership = loadLobbyMembershipPort.loadByPlayerId(receiverPlayerId);

            // Get players
            var senderPlayer = senderMembership.getMember();
            var receiverPlayer = receiverMembership.getMember();

            log.info("Adding receiver {} to sender's lobby", receiverPlayer.getUsername());

            // Add receiver to sender's lobby as a participant
            senderMembership.addParticipant(receiverPlayer);

            // Add receiver to the lobby
            receiverMembership.joinLobby(senderMembership.getLobby(), senderPlayer);

            // Save both memberships
            for (SaveLobbyMembershipPort port : saveLobbyMembershipPorts) {
                port.save(senderMembership);
                port.save(receiverMembership);
            }

            log.info("Successfully added receiver {} to lobby {}", receiverPlayer.getUsername(), lobbyId.id());
        } catch (Exception e) {
            log.error("Error handling LobbyInvitationAcceptedEvent", e);
            throw e;
        }
    }
}
