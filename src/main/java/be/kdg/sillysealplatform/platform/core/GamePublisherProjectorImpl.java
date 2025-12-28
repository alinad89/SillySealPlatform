package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.domain.value.Game;
import be.kdg.sillysealplatform.platform.port.in.projector.GamePublishedProjector;
import be.kdg.sillysealplatform.platform.port.in.dto.command.RegisterGameCommand;
import be.kdg.sillysealplatform.platform.port.out.SaveGamePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class GamePublisherProjectorImpl implements GamePublishedProjector {
    private final SaveGamePort saveGamePort;

    @Override
    public void project(RegisterGameCommand command) {
        var game = Game.project(
                command.id(),
                command.name(),
                command.description(),
                command.thumbnail(),
                command.coverImageUrl(),
                command.rules(),
                command.shortDescription(),
                command.version(),
                command.tags(),
                command.achievements(),
                command.url(),
                command.external(),
                command.price()
        );
        saveGamePort.save(game);
    }
}
