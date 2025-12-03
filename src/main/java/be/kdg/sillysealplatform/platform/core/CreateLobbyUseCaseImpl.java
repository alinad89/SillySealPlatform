package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.domain.Lobby;
import be.kdg.sillysealplatform.platform.domain.Player;
import be.kdg.sillysealplatform.platform.domain.value.Game;
import be.kdg.sillysealplatform.platform.port.in.CreateLobbyUseCase;
import be.kdg.sillysealplatform.platform.port.in.command.CreateLobbyCommand;
import be.kdg.sillysealplatform.platform.port.out.LoadGamePort;
import be.kdg.sillysealplatform.platform.port.out.LoadPlayerPort;
import be.kdg.sillysealplatform.platform.port.out.SaveLobbyPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class CreateLobbyUseCaseImpl implements CreateLobbyUseCase {
    private final SaveLobbyPort saveLobbyPort;
    private final LoadPlayerPort loadPlayerPort;
    private final LoadGamePort loadGamePort;

    @Override
    public Lobby handle(CreateLobbyCommand command) {
        Player player = loadPlayerPort.loadPlayerBySub(command.sub());
        Game game = loadGamePort.loadById(command.gameId());
        Lobby lobby = Lobby.create(player.getId(),game);
        saveLobbyPort.save(lobby);
        return lobby;
    }
}
