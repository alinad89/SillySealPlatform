package be.kdg.sillysealplatform.chatbot.adapter.in.response;

import java.util.List;

public record RagVaultContentResponse(
        List<String> content,
        int totalChunks
) {
}
