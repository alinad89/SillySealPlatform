package be.kdg.sillysealplatform.chatbot.adapter.out.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record RagVaultContentResponse(
        List<String> content,
        @JsonProperty("total_chunks")
        int totalChunks
) {
}
