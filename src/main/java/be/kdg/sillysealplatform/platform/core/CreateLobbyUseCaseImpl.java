package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.domain.lobby.Lobby;
import be.kdg.sillysealplatform.platform.domain.Player;
import be.kdg.sillysealplatform.platform.domain.value.Game;
import be.kdg.sillysealplatform.platform.port.in.CreateLobbyUseCase;
import be.kdg.sillysealplatform.platform.port.in.command.CreateLobbyCommand;
import be.kdg.sillysealplatform.platform.port.out.LoadGamePort;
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
public class CreateLobbyUseCaseImpl implements CreateLobbyUseCase {
    private final LoadPlayerPort loadPlayerPort;
    private final LoadLobbyMembershipPort loadLobbyMembershipPort;
    private final List<SaveLobbyMembershipPort> saveLobbyMembershipPorts;
    private final LoadGamePort loadGamePort;

    @Override
    public Lobby handle(CreateLobbyCommand command) {
        Player player = loadPlayerPort.loadPlayerBySub(command.sub());
        Game game = loadGamePort.loadById(command.gameId());
        var membership = loadLobbyMembershipPort.loadByPlayerId(player.getId());
        membership.createLobby(game, command.aiType(), command.aiDifficulty());
        for (SaveLobbyMembershipPort port : saveLobbyMembershipPorts) {
            membership = port.save(membership);
        }
        return membership.getLobby();
    }
}
