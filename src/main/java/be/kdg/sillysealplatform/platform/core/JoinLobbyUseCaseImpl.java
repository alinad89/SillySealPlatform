package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.domain.Player;
import be.kdg.sillysealplatform.platform.domain.lobby.LobbyMembership;
import be.kdg.sillysealplatform.platform.domain.value.PlayerId;
import be.kdg.sillysealplatform.platform.port.in.JoinLobbyUseCase;
import be.kdg.sillysealplatform.platform.port.in.command.JoinLobbyCommand;
import be.kdg.sillysealplatform.platform.port.out.LoadLobbyMembershipPort;
import be.kdg.sillysealplatform.platform.port.out.LoadPlayerPort;
import be.kdg.sillysealplatform.platform.port.out.SaveLobbyMembershipPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class JoinLobbyUseCaseImpl implements JoinLobbyUseCase {

    private final LoadPlayerPort loadPlayerPort;
    private final LoadLobbyMembershipPort loadLobbyMembershipPort;
    private final List<SaveLobbyMembershipPort> saveLobbyMembershipPorts;

    @Override
    public void handle(JoinLobbyCommand command) {
        // Load the lobby owner's membership
        var ownerMembership = loadLobbyMembershipPort.loadByPlayerId(new PlayerId(command.lobbyOwnerId()));

        // Load the joining player
        Player joiningPlayer = loadPlayerPort.loadPlayerById(new PlayerId(command.playerId()));

        // Load the joining player's membership
        var joinerMembership = loadLobbyMembershipPort.loadByPlayerId(new PlayerId(command.playerId()));

        // Join the lobby
        joinerMembership.joinLobby(ownerMembership.getLobby(), ownerMembership.getMember());

        // Update the owner's other participants list to include the joining player
        ownerMembership.getOtherParticipants().add(joiningPlayer);

        // Save both memberships
        saveLobbyMembershipPorts.forEach(port -> {
            port.save(joinerMembership);
            port.save(ownerMembership);
        });
    }
}
