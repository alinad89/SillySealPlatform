package be.kdg.sillysealplatform.chatbot.core.view;

import java.util.List;

public record RagVaultContentView(
        List<String> content,
        int totalChunks
) {
}
