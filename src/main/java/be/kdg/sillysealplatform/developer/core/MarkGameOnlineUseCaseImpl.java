package be.kdg.sillysealplatform.developer.core;

import be.kdg.sillysealplatform.developer.domain.Administrator;
import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.domain.exception.AdminNotFoundException;
import be.kdg.sillysealplatform.developer.domain.exception.GameNotFoundException;
import be.kdg.sillysealplatform.developer.domain.ports.in.MarkGameOnlineUseCase;
import be.kdg.sillysealplatform.developer.domain.ports.in.command.MarkGameOnlineCommand;
import be.kdg.sillysealplatform.developer.domain.ports.out.LoadAdminPort;
import be.kdg.sillysealplatform.developer.domain.ports.out.LoadGamePort;
import be.kdg.sillysealplatform.developer.domain.ports.out.SaveAdminPort;
import be.kdg.sillysealplatform.developer.domain.ports.out.SaveGamePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class MarkGameOnlineUseCaseImpl implements MarkGameOnlineUseCase {

    private final LoadAdminPort loadAdminPort;
    private final LoadGamePort loadGamePort;
    private final List<SaveGamePort> saveGamePorts;



    @Override
    public void markGameOnline(MarkGameOnlineCommand command) {

        loadAdminPort.findById(command.adminId())
                .orElseThrow(() -> new AdminNotFoundException(command.adminId()));

        Game game = loadGamePort.load(command.gameId())
                .orElseThrow(() -> new GameNotFoundException(command.gameId()));

        game.markOnline();
        saveGamePorts.forEach(port -> port.save(game));
    }
}
