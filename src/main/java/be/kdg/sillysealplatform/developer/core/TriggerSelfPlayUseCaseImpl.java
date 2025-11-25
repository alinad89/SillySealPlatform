package be.kdg.sillysealplatform.developer.core;

import be.kdg.sillysealplatform.common.events.GameSelfPlayRequestedEvent;
import be.kdg.sillysealplatform.developer.domain.Administrator;
import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.domain.GameStatus;
import be.kdg.sillysealplatform.developer.domain.exception.AdminNotFoundException;
import be.kdg.sillysealplatform.developer.domain.exception.GameNotFoundException;
import be.kdg.sillysealplatform.developer.domain.exception.InvalidGameStatusException;
import be.kdg.sillysealplatform.developer.domain.ports.in.command.TriggerSelfPlayCommand;
import be.kdg.sillysealplatform.developer.ports.in.TriggerSelfPlayUseCase;
import be.kdg.sillysealplatform.developer.ports.out.LoadAdminPort;
import be.kdg.sillysealplatform.developer.ports.out.LoadGamePort;
import be.kdg.sillysealplatform.developer.ports.out.SaveAdminPort;
import be.kdg.sillysealplatform.developer.ports.out.SaveGamePort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class TriggerSelfPlayUseCaseImpl implements TriggerSelfPlayUseCase {

    private final LoadGamePort loadGamePort;
    private final LoadAdminPort loadAdminPort;
    private final List<SaveAdminPort> saveAdminPorts;
    private final List<SaveGamePort> saveGamePorts;

    public TriggerSelfPlayUseCaseImpl(
            LoadGamePort loadGamePort,
            LoadAdminPort loadAdminPort,
            List<SaveAdminPort> saveAdminPorts, List<SaveGamePort> saveGamePorts
    ) {
        this.loadGamePort = loadGamePort;
        this.loadAdminPort = loadAdminPort;
        this.saveAdminPorts = saveAdminPorts;
        this.saveGamePorts = saveGamePorts;
    }

    @Override
    public void trigger(TriggerSelfPlayCommand command) {
        Game game = loadGamePort.load(command.gameId())
                .orElseThrow(() -> new GameNotFoundException(command.gameId()));

        if (game.getStatus() != GameStatus.ONLINE) {
            throw new InvalidGameStatusException(
                    "Game must be ONLINE to trigger self-play. Current status: " + game.getStatus()
            );
        }

        Administrator admin = loadAdminPort.findById(command.adminId())
                .orElseThrow(() -> new AdminNotFoundException(command.adminId()));


        var mctsConfigDomain = command.mctsConfig().toDomain();
        game.requestSelfPlay(command.episodes(), mctsConfigDomain);

        for(SaveGamePort saveGamePort: saveGamePorts){
            saveGamePort.save(game);
        }

        for (SaveAdminPort savePort : saveAdminPorts) {
            savePort.save(admin);
        }
    }
}
