package be.kdg.sillysealplatform.platform.adapter.in.response;

import be.kdg.sillysealplatform.platform.domain.Player;

public record PlayerSearchResponse(
    String id,
    String username
) {
    public static PlayerSearchResponse fromDomain(Player player) {
        return new PlayerSearchResponse(player.getId().id().toString(), player.getUsername());
    }
}
