package be.kdg.sillysealplatform.developer.domain.exception;

import be.kdg.sillysealplatform.developer.adapters.in.dto.request.ChangeGameStatusAction;
import be.kdg.sillysealplatform.developer.domain.GameStatus;

public class UnsupportedGameStatusChangeException extends RuntimeException {

    public UnsupportedGameStatusChangeException(ChangeGameStatusAction status) {
        super("Unsupported status change: " + status);
    }
}
