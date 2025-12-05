package be.kdg.sillysealplatform.platform.domain.value;

import be.kdg.sillysealplatform.platform.domain.GameLibrary;
import be.kdg.sillysealplatform.platform.domain.lobby.LobbyMembership;
import be.kdg.sillysealplatform.platform.domain.Player;

public record PlayerWithSupportingEntities(
        Player player,
        GameLibrary gameLibrary,
        LobbyMembership membership
) {
}
