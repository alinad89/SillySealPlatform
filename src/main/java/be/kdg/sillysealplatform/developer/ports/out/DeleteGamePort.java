package be.kdg.sillysealplatform.developer.ports.out;

import be.kdg.sillysealplatform.developer.domain.GameId;

public interface DeleteGamePort {
    void delete(GameId gameId);
}
