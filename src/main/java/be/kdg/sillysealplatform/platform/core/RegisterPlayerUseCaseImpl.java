package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.domain.Player;
import be.kdg.sillysealplatform.platform.domain.value.ExternalPlayerReference;
import be.kdg.sillysealplatform.platform.port.in.usecase.RegisterPlayerUseCase;
import be.kdg.sillysealplatform.platform.port.in.dto.command.RegisterPlayerCommand;
import be.kdg.sillysealplatform.platform.port.out.SaveGameLibraryPort;
import be.kdg.sillysealplatform.platform.port.out.SaveLobbyMembershipPort;
import be.kdg.sillysealplatform.platform.port.out.SavePlayerPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class RegisterPlayerUseCaseImpl implements RegisterPlayerUseCase {
    private final List<SavePlayerPort> savePlayerPorts;
    private final List<SaveGameLibraryPort> saveGameLibraryPorts;
    private final List<SaveLobbyMembershipPort> saveLobbyMembershipPorts;

    @Override
    public Player registerPlayer(RegisterPlayerCommand command) {
        var createdPlayerWithGameLibrary = Player.create(
                command.username(),
                command.email(),
                ExternalPlayerReference.of(command.sub())
        );
        var createdPlayer = createdPlayerWithGameLibrary.player();

        for (SavePlayerPort savePlayerPort : savePlayerPorts) {
            createdPlayer = savePlayerPort.save(createdPlayer);
        }

        for (SaveGameLibraryPort saveGameLibraryPort : saveGameLibraryPorts){
            saveGameLibraryPort.save(createdPlayerWithGameLibrary.gameLibrary());
        }
        for (SaveLobbyMembershipPort saveLobbyMembershipPort : saveLobbyMembershipPorts) {
            saveLobbyMembershipPort.save(createdPlayerWithGameLibrary.membership());
        }

        return createdPlayer;
    }
}
