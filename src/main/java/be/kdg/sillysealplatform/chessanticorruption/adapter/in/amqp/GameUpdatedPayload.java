package be.kdg.sillysealplatform.chessanticorruption.adapter.in.amqp;
import com.fasterxml.jackson.annotation.JsonProperty;

public record GameUpdatedPayload(
        @JsonProperty("gameId") String gameId,
        @JsonProperty("whitePlayerId") String whitePlayerId,
        @JsonProperty("whitePlayerName") String whitePlayerName,
        @JsonProperty("blackPlayerId") String blackPlayerId,
        @JsonProperty("blackPlayerName") String blackPlayerName,
        @JsonProperty("whitePlayer") String whitePlayer, // fallback for old payload shape
        @JsonProperty("blackPlayer") String blackPlayer, // fallback for old payload shape
        @JsonProperty("currentFen") String currentFen,
        @JsonProperty("status") String status,
        @JsonProperty("updateType") String updateType,
        @JsonProperty("messageType") String messageType,
        @JsonProperty("timestamp") String timestamp
) {
}
