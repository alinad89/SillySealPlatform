package be.kdg.sillysealplatform.developer.domain.exception;

import be.kdg.sillysealplatform.developer.domain.value.id.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.value.id.GameId;
import be.kdg.sillysealplatform.developer.domain.GameStatus;
import lombok.Getter;

@Getter
public class GameRemovalNotAllowedException extends RuntimeException {

    public enum Reason {
        NOT_ADMIN,
        WRONG_DEVELOPER,
        INVALID_STATUS
    }

    private final GameId gameId;
    private final GameStatus status;        // may be null
    private final DeveloperId requestedBy;  // may be null
    private final DeveloperId ownerId;      // may be null
    private final Reason reason;

    private GameRemovalNotAllowedException(
            GameId gameId,
            GameStatus status,
            DeveloperId requestedBy,
            DeveloperId ownerId,
            Reason reason,
            String message
    ) {
        super(message);
        this.gameId = gameId;
        this.status = status;
        this.requestedBy = requestedBy;
        this.ownerId = ownerId;
        this.reason = reason;
    }

    // 1) not an admin user tries to delete
    public static GameRemovalNotAllowedException notAdmin(GameId gameId, DeveloperId requestedBy) {
        String msg = "User %s is not allowed to remove game %s because they are not an admin."
                .formatted(requestedBy, gameId);
        return new GameRemovalNotAllowedException(
                gameId,
                null,
                requestedBy,
                null,
                Reason.NOT_ADMIN,
                msg
        );
    }

    // 2) wrong developer (does not own the game)
    public static GameRemovalNotAllowedException wrongDeveloper(
            GameId gameId,
            DeveloperId requestedBy,
            DeveloperId ownerId
    ) {
        String msg = "Developer %s is not allowed to remove game %s because it belongs to %s."
                .formatted(requestedBy, gameId, ownerId);
        return new GameRemovalNotAllowedException(
                gameId,
                null,
                requestedBy,
                ownerId,
                Reason.WRONG_DEVELOPER,
                msg
        );
    }

    // 3) invalid status (e.g. ONLINE)
    public static GameRemovalNotAllowedException invalidStatus(GameId gameId, GameStatus status) {
        String msg = "Cannot remove game %s with status %s."
                .formatted(gameId, status);
        return new GameRemovalNotAllowedException(
                gameId,
                status,
                null,
                null,
                Reason.INVALID_STATUS,
                msg
        );
    }

}
