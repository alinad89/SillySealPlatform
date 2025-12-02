package be.kdg.sillysealplatform.platform.domain.value;

import be.kdg.sillysealplatform.platform.domain.GameLibrary;
import be.kdg.sillysealplatform.platform.domain.Player;

public record PlayerWithGameLibrary(
        Player player,
        GameLibrary gameLibrary
) {
}
