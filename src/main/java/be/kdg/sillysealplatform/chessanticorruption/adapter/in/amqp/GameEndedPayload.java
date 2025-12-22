package be.kdg.sillysealplatform.chessanticorruption.adapter.in.amqp;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record GameEndedPayload(
        @JsonProperty("gameId") String gameId,
        @JsonProperty("whitePlayerId") String whitePlayerId,
        @JsonProperty("whitePlayerName") String whitePlayerName,
        @JsonProperty("whitePlayer") String whitePlayer, // fallback for older payloads
        @JsonProperty("blackPlayerId") String blackPlayerId,
        @JsonProperty("blackPlayerName") String blackPlayerName,
        @JsonProperty("blackPlayer") String blackPlayer, // fallback for older payloads
        @JsonProperty("finalFen") String finalFen,
        @JsonProperty("final_fen") String finalFenSnakeCase, // fallback for snake_case messages
        @JsonProperty("endReason") String endReason,
        @JsonProperty("end_reason") String endReasonSnakeCase, // fallback for snake_case messages
        @JsonProperty("winner") String winner,
        @JsonProperty("totalMoves") Integer totalMoves,
        @JsonProperty("total_moves") Integer totalMovesSnakeCase, // fallback for snake_case messages
        @JsonProperty("messageType") String messageType,
        @JsonProperty("message_type") String messageTypeSnakeCase,
        @JsonProperty("timestamp") String timestamp
) {
    public String resolvedFinalFen() {
        return finalFen != null && !finalFen.isBlank() ? finalFen : finalFenSnakeCase;
    }

    public String resolvedEndReason() {
        return endReason != null && !endReason.isBlank() ? endReason : endReasonSnakeCase;
    }

    public Integer resolvedTotalMoves() {
        return totalMoves != null ? totalMoves : totalMovesSnakeCase;
    }
}
