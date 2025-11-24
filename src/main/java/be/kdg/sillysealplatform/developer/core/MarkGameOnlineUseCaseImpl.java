package be.kdg.sillysealplatform.developer.core;

import be.kdg.sillysealplatform.developer.domain.Administrator;
import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.domain.exception.AdminNotFoundException;
import be.kdg.sillysealplatform.developer.domain.exception.GameNotFoundException;
import be.kdg.sillysealplatform.developer.domain.ports.in.MarkGameOnlineUseCase;
import be.kdg.sillysealplatform.developer.domain.ports.in.command.MarkGameOnlineCommand;
import be.kdg.sillysealplatform.developer.domain.ports.out.LoadAdminPort;
import be.kdg.sillysealplatform.developer.domain.ports.out.LoadGamePort;
import be.kdg.sillysealplatform.developer.domain.ports.out.SaveGamePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MarkGameOnlineUseCaseImpl implements MarkGameOnlineUseCase {

    private final LoadAdminPort loadAdminPort;
    private final LoadGamePort loadGamePort;
    private final SaveGamePort saveGamePort;


    @Override
    public void markGameOnline(MarkGameOnlineCommand command) {

        Administrator admin = loadAdminPort.findById(command.adminId())
                .orElseThrow(() -> new AdminNotFoundException(command.adminId()));


        Game game = loadGamePort.load(command.gameId())
                .orElseThrow(() -> new GameNotFoundException(command.gameId()));


        Game updated = admin.markGameOnline(game);


        saveGamePort.save(updated);
    }
}
