package be.kdg.sillysealplatform.chatbot.adapter.out.chatbotservice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record RagVaultAddResponse(
        @JsonProperty("chunks_added")
        int chunksAdded,
        String message
) {
}
