package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.port.in.usecase.SetLobbyModeToPveWithMLUseCase;
import be.kdg.sillysealplatform.platform.port.in.dto.command.SetLobbyModeToPveWithMLCommand;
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
public class SetLobbyModeToPveWithMLUseCaseImpl implements SetLobbyModeToPveWithMLUseCase  {

    private final LoadLobbyMembershipPort loadLobbyMembershipPort;
    private final List<SaveLobbyMembershipPort> saveLobbyMembershipPorts;
    private final LoadPlayerPort loadPlayerPort;

    @Override
    public void handle(SetLobbyModeToPveWithMLCommand command) {
        var loadedPlayer = loadPlayerPort.loadPlayerBySub(command.externalReference());
        var loadedMembership = loadLobbyMembershipPort.loadByPlayerId(loadedPlayer.getId());
        loadedMembership.setLobbyToPveModeWithMl();
        saveLobbyMembershipPorts.forEach(p -> p.save(loadedMembership));
    }
}
