package be.kdg.sillysealplatform.chessanticorruption.adapter.in.amqp;

public record GameCreatedPayload(
        String gameId,
        String whitePlayer,
        String blackPlayer,
        String currentFen,
        String status,
        String messageType,
        String timestamp
) {
}
