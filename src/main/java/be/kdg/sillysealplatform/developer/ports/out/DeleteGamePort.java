package be.kdg.sillysealplatform.developer.ports.out;

import be.kdg.sillysealplatform.developer.domain.Game;

public interface DeleteGamePort {
    void delete(Game game);
}
