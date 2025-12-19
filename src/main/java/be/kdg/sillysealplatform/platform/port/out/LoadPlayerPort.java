package be.kdg.sillysealplatform.platform.port.out;

import be.kdg.sillysealplatform.platform.domain.Player;
import be.kdg.sillysealplatform.platform.domain.value.PlayerId;

import java.util.List;

public interface LoadPlayerPort {
    Player loadPlayerById(PlayerId playerId);
    Player loadPlayerBySub(String sub);
    List<Player> loadAllPlayersExceptCurrentByUsername(Player currentPlayer, String username);
}
