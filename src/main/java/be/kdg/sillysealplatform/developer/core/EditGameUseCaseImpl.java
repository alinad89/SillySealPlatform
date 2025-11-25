package be.kdg.sillysealplatform.developer.core;

import be.kdg.sillysealplatform.developer.domain.Developer;
import be.kdg.sillysealplatform.developer.domain.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.domain.GameId;
import be.kdg.sillysealplatform.developer.domain.exception.DeveloperNotFoundException;
import be.kdg.sillysealplatform.developer.domain.exception.GameNotFoundException;
import be.kdg.sillysealplatform.developer.domain.ports.in.EditGameUseCase;
import be.kdg.sillysealplatform.developer.domain.ports.in.command.EditGameCommand;
import be.kdg.sillysealplatform.developer.domain.ports.out.LoadDeveloperPort;
import be.kdg.sillysealplatform.developer.domain.ports.out.LoadGamePort;
import be.kdg.sillysealplatform.developer.domain.ports.out.SaveGamePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EditGameUseCaseImpl implements EditGameUseCase {

    private final List<SaveGamePort> saveGamePorts;
    private final LoadGamePort loadGamePort;

    @Override
    public void editGame(EditGameCommand command) {
        Game game = loadGamePort.load(command.gameId())
                .orElseThrow(() -> new GameNotFoundException(command.gameId()));

        boolean hasMetadataChanges =
                command.description() != null ||
                        command.rules() != null ||
                        command.shortDescription() != null ||
                        command.tags() != null ||
                        command.version() != null;

        if (hasMetadataChanges) {
            game.updateMetadata(
                    command.description() != null ? command.description() : game.getDescription(),
                    command.rules() != null ? command.rules() : game.getRules(),
                    command.shortDescription() != null ? command.shortDescription() : game.getShortDescription(),
                    command.tags() != null ? command.tags() : game.getTags(),
                    command.version() != null ? command.version() : game.getVersion()
            );
        }

        if (command.thumbnailUrl() != null || command.coverImageUrl() != null) {
            String newThumbnail = command.thumbnailUrl() != null ? command.thumbnailUrl() : game.getThumbnailUrl();
            String newCover = command.coverImageUrl() != null ? command.coverImageUrl() : game.getCoverImageUrl();
            game.updateImages(newThumbnail, newCover);
        }

        if (command.backendBundleUrl() != null) {
            game.updateBackendBundle(command.backendBundleUrl());
        }


        saveGamePorts.forEach(port -> port.save(game));
    }
}
