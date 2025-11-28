package be.kdg.sillysealplatform.social.ports.out.playerProjection;

import be.kdg.sillysealplatform.social.domain.PlayerProjection;

public interface SavePlayerProjectionPort {
    PlayerProjection save(PlayerProjection playerProjection);
}
