package be.kdg.sillysealplatform.chatbot.port.in.dto.command;

public record AddRagContentCommand(
        String content,
        boolean autoChunk
) {
}
