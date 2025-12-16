package be.kdg.sillysealplatform.platform.port.out;

import be.kdg.sillysealplatform.platform.domain.GameHistory;

public interface SaveGameHistoryPort {
    GameHistory save(GameHistory gameHistory);
}
