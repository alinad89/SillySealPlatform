package be.kdg.sillysealplatform.chatbot.port.in.dto.view;

public record RagVaultAddView(
        int chunksAdded,
        String message
) {
}
