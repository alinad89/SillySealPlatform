package be.kdg.sillysealplatform.chatbot.adapter.in.request;

import com.fasterxml.jackson.annotation.JsonProperty;

public record AddRagContentRequest(
        String content,
        @JsonProperty("auto_chunk")
        boolean autoChunk
) {
}
