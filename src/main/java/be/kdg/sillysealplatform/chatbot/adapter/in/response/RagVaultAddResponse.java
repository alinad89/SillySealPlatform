package be.kdg.sillysealplatform.chatbot.adapter.in.response;

public record RagVaultAddResponse(
        int chunksAdded,
        String message
) {
}
