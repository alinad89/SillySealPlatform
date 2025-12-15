package be.kdg.sillysealplatform.platform.port.out;

import be.kdg.sillysealplatform.platform.domain.GameLibrary;
import be.kdg.sillysealplatform.platform.domain.value.PlayerId;

public interface LoadGameLibraryPort {
    GameLibrary loadByOwner(PlayerId ownerId);
}
