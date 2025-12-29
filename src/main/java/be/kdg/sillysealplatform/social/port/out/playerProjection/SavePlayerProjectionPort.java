package be.kdg.sillysealplatform.social.port.out.playerProjection;

import be.kdg.sillysealplatform.social.domain.PlayerProjection;

public interface SavePlayerProjectionPort {
    PlayerProjection save(PlayerProjection playerProjection);
}
