package be.kdg.sillysealplatform.developer.adapters.in.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;

public record AddRagContentRequest(
        String content,
        @JsonProperty("auto_chunk")
        boolean autoChunk
) {
}
