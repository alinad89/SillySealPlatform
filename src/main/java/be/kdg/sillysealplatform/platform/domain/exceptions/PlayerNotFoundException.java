package be.kdg.sillysealplatform.platform.domain.exceptions;

import be.kdg.sillysealplatform.platform.domain.value.PlayerId;

public class PlayerNotFoundException extends RuntimeException {
    public PlayerNotFoundException(PlayerId id) {
        super("Player %s not found. Please register first.".formatted(id.id()));
    }

    public PlayerNotFoundException(String sub) {
        super("Player with subject %s not found. Please register first.".formatted(sub));
    }
}
