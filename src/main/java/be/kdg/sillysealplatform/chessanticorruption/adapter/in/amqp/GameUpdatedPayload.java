package be.kdg.sillysealplatform.chessanticorruption.adapter.in.amqp;
public record GameUpdatedPayload(
        String gameId,
        String whitePlayer,
        String blackPlayer,
        String currentFen,
        String status,
        String updateType,
        String messageType,
        String timestamp
) {
}
