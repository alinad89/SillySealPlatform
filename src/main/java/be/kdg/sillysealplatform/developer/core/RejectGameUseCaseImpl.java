// be/kdg/sillysealplatform/developer/core/RejectGameUseCaseImpl.java
package be.kdg.sillysealplatform.developer.core;

import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.domain.exception.AdminNotFoundException;
import be.kdg.sillysealplatform.developer.domain.exception.GameNotFoundException;
import be.kdg.sillysealplatform.developer.ports.in.RejectGameUseCase;
import be.kdg.sillysealplatform.developer.ports.in.command.RejectGameCommand;
import be.kdg.sillysealplatform.developer.ports.out.LoadAdminPort;
import be.kdg.sillysealplatform.developer.ports.out.LoadGamePort;
import be.kdg.sillysealplatform.developer.ports.out.SaveGamePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class RejectGameUseCaseImpl implements RejectGameUseCase {

    private final LoadAdminPort loadAdminPort;
    private final LoadGamePort loadGamePort;
    private final List<SaveGamePort> saveGamePorts;

    @Override
    public void reject(RejectGameCommand command) {

        loadAdminPort.findById(command.adminId())
                .orElseThrow(() -> new AdminNotFoundException(command.adminId()));

        Game game = loadGamePort.load(command.gameId())
                .orElseThrow(() -> new GameNotFoundException(command.gameId()));

        game.reject();

        saveGamePorts.forEach(port -> port.save(game));
    }
}
