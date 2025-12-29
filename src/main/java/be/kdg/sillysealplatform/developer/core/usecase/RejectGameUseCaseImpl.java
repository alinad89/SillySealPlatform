// be/kdg/sillysealplatform/developer/core/RejectGameUseCaseImpl.java
package be.kdg.sillysealplatform.developer.core.usecase;

import be.kdg.sillysealplatform.developer.domain.game.Game;
import be.kdg.sillysealplatform.developer.domain.exception.AdminNotFoundException;
import be.kdg.sillysealplatform.developer.domain.exception.GameNotFoundException;
import be.kdg.sillysealplatform.developer.port.in.dto.command.RejectGameCommand;
import be.kdg.sillysealplatform.developer.port.in.usecase.RejectGameUseCase;
import be.kdg.sillysealplatform.developer.port.out.LoadAdminPort;
import be.kdg.sillysealplatform.developer.port.out.LoadGamePort;
import be.kdg.sillysealplatform.developer.port.out.SaveGamePort;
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

        loadAdminPort.findByExternalReference(command.adminReference())
                .orElseThrow(() -> new RuntimeException("Admin not found with external reference: " + command.adminReference().sub()));

        Game game = loadGamePort.load(command.gameId())
                .orElseThrow(() -> new GameNotFoundException(command.gameId()));

        game.reject();

        saveGamePorts.forEach(port -> port.save(game));
    }
}
