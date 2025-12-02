package be.kdg.sillysealplatform.platform.port.out;

import be.kdg.sillysealplatform.platform.domain.GameLibrary;

import java.util.Optional;

public interface SaveGameLibraryPort {
    Optional<GameLibrary> save(GameLibrary gameLibrary);
}
