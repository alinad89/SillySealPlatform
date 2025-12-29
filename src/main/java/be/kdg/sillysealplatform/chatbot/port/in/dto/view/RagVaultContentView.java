package be.kdg.sillysealplatform.chatbot.port.in.dto.view;

import java.util.List;

public record RagVaultContentView(
        List<String> content,
        int totalChunks
) {
}
