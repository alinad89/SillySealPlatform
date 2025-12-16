package be.kdg.sillysealplatform.chatbot.adapter.out.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record RagVaultAddResponse(
        @JsonProperty("chunks_added")
        int chunksAdded,
        String message
) {
}
