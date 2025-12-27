package be.kdg.sillysealplatform.developer.port.out;

import be.kdg.sillysealplatform.developer.domain.Game;

public interface DeleteGamePort {
    void delete(Game game);
}
