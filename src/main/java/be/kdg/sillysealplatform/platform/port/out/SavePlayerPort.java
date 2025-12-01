package be.kdg.sillysealplatform.platform.port.out;

import be.kdg.sillysealplatform.platform.domain.Player;

public interface SavePlayerPort {
    Player save(Player player);
}
