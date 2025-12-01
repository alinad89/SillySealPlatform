package be.kdg.sillysealplatform.platform.port.out;

import be.kdg.sillysealplatform.platform.domain.Player;
import be.kdg.sillysealplatform.platform.domain.value.PlayerId;

public interface LoadPlayerPort {
    Player loadPlayerById(PlayerId playerId);
    Player loadPlayerBySub(String sub);
}
