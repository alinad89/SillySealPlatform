package be.kdg.sillysealplatform.developer.adapter.in.dto.response;

import java.time.Instant;

public record ErrorResponseDto(
        Instant timestamp,
        int status,
        String error,
        String message,
        String path
) {
}
