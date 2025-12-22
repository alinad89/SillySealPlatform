package be.kdg.sillysealplatform.chatbot.adapter.out.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record RagVaultAddRequest(
        String content,
        @JsonProperty("auto_chunk")
        boolean autoChunk
) {
}
