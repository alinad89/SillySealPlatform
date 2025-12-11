package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.adapter.out.SessionLinkWebSocketAdapter;
import be.kdg.sillysealplatform.platform.domain.Player;
import be.kdg.sillysealplatform.platform.domain.lobby.GameStartStrategyFactory;
import be.kdg.sillysealplatform.platform.port.in.StartGameUseCase;
import be.kdg.sillysealplatform.platform.port.in.command.StartGameCommand;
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
public class StartGameUseCaseImpl implements StartGameUseCase {
    private final LoadPlayerPort loadPlayerPort;
    private final LoadLobbyMembershipPort loadLobbyMembershipPort;
    private final List<SaveLobbyMembershipPort> saveLobbyMembershipPorts;

    @Override
    public void handle(StartGameCommand command) {
        Player player = loadPlayerPort.loadPlayerBySub(command.sub());
        var membership = loadLobbyMembershipPort.loadByPlayerId(player.getId());
        membership.startGame();
        saveLobbyMembershipPorts.forEach(p -> p.save(membership));
    }
}

