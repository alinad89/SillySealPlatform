package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.port.in.usecase.SetLobbyModeToPveUseCase;
import be.kdg.sillysealplatform.platform.port.in.dto.command.SetLobbyModeToPveCommand;
import be.kdg.sillysealplatform.platform.port.out.LoadLobbyMembershipPort;
import be.kdg.sillysealplatform.platform.port.out.LoadPlayerPort;
import be.kdg.sillysealplatform.platform.port.out.SaveLobbyMembershipPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
@Deprecated
public class SetLobbyModeToPveUseCaseImpl implements SetLobbyModeToPveUseCase {

    private final LoadLobbyMembershipPort loadLobbyMembershipPort;
    private final List<SaveLobbyMembershipPort> saveLobbyMembershipPorts;
    private final LoadPlayerPort loadPlayerPort;

    @Override
    public void handle(SetLobbyModeToPveCommand command) {
        var loadedPlayer = loadPlayerPort.loadPlayerBySub(command.externalReference());
        var loadedMembership = loadLobbyMembershipPort.loadByPlayerId(loadedPlayer.getId());
        loadedMembership.setLobbyToPveMode();
        saveLobbyMembershipPorts.forEach(p -> p.save(loadedMembership));
    }
}
