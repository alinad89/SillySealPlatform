package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.domain.Player;
import be.kdg.sillysealplatform.platform.domain.value.LobbyId;
import be.kdg.sillysealplatform.platform.domain.value.PlayerId;
import be.kdg.sillysealplatform.platform.port.in.LobbyInvitationAcceptedProjector;
import be.kdg.sillysealplatform.platform.port.in.command.ProjectLobbyInvitationAcceptedCommand;
import be.kdg.sillysealplatform.platform.port.out.LoadLobbyMembershipPort;
import be.kdg.sillysealplatform.platform.port.out.LoadPlayerPort;
import be.kdg.sillysealplatform.platform.port.out.SaveLobbyMembershipPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@RequiredArgsConstructor
@Transactional
@Slf4j
public class LobbyInvitationAcceptedProjectorImpl implements LobbyInvitationAcceptedProjector {

    private final LoadPlayerPort loadPlayerPort;
    private final LoadLobbyMembershipPort loadLobbyMembershipPort;
    private final List<SaveLobbyMembershipPort> saveLobbyMembershipPorts;

    @Override
    public void project(ProjectLobbyInvitationAcceptedCommand command) {
        log.info("Projecting lobby invitation accepted - lobbyId: {}, senderId: {}, receiverId: {}",
                command.lobbyId(), command.senderId(), command.receiverId());

        // Load the lobby owners  membership
        var lobbyId = new LobbyId(command.lobbyId());
        var senderMembership = loadLobbyMembershipPort.loadByLobbyId(lobbyId).getFirst();

        // Load the joining player (receiver)
        var receiverId = new PlayerId(command.receiverId());
        Player receiverPlayer = loadPlayerPort.loadPlayerById(receiverId);

        // Load the receivers membership
        var receiverMembership = loadLobbyMembershipPort.loadByPlayerId(receiverId);

        // Get the sender player
        var senderPlayer = senderMembership.getMember();

        log.info("Adding receiver {} to sender's lobby {}", receiverPlayer.getUsername(), lobbyId.id());

        // Add receiver to senders lobby as a participant
        senderMembership.addParticipant(receiverPlayer);

        // Join the receiver to the lobby
        receiverMembership.joinLobby(senderMembership.getLobby(), senderPlayer);

        // Save both memberships
        for (SaveLobbyMembershipPort port : saveLobbyMembershipPorts) {
            port.save(senderMembership);
            port.save(receiverMembership);
        }

        log.info("Successfully projected receiver {} joining lobby {}", receiverPlayer.getUsername(), lobbyId.id());
    }
}
