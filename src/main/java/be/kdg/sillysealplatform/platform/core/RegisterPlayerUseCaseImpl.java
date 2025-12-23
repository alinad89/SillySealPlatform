package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.domain.Player;
import be.kdg.sillysealplatform.platform.port.in.RegisterPlayerUseCase;
import be.kdg.sillysealplatform.platform.port.in.command.RegisterPlayerCommand;
import be.kdg.sillysealplatform.platform.port.out.SaveGameLibraryPort;
import be.kdg.sillysealplatform.platform.port.out.SaveLobbyMembershipPort;
import be.kdg.sillysealplatform.platform.port.out.SavePlayerPort;
import be.kdg.sillysealplatform.social.ports.in.PlayerProjectionProjector;
import be.kdg.sillysealplatform.social.ports.in.command.ProjectPlayerProjectionCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class RegisterPlayerUseCaseImpl implements RegisterPlayerUseCase {
    private final List<SavePlayerPort> savePlayerPorts;
    private final SaveGameLibraryPort saveGameLibraryPort;
    private final List<SaveLobbyMembershipPort> saveLobbyMembershipPorts;
    private final PlayerProjectionProjector playerProjectionProjector;

    @Override
    public Player registerPlayer(RegisterPlayerCommand command) {
        var createdPlayerWithGameLibrary = Player.create(command.username(), command.email(), command.sub());
        var createdPlayer = createdPlayerWithGameLibrary.player();

        for (SavePlayerPort savePlayerPort : savePlayerPorts) {
            createdPlayer = savePlayerPort.save(createdPlayer);
        }

        saveGameLibraryPort.save(createdPlayerWithGameLibrary.gameLibrary());
        for (SaveLobbyMembershipPort saveLobbyMembershipPort : saveLobbyMembershipPorts) {
            saveLobbyMembershipPort.save(createdPlayerWithGameLibrary.membership());
        }

        // Synchronously create player projection for social context
        // This ensures the projection exists immediately after registration
        playerProjectionProjector.project(new ProjectPlayerProjectionCommand(
                createdPlayer.getId().id(),
                createdPlayer.getSub(),
                createdPlayer.getUsername(),
                createdPlayer.getEmail()
        ));

        return createdPlayer;
    }
}
