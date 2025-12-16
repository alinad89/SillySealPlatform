package be.kdg.sillysealplatform.chatbot.port.in.command;

public record AddRagContentCommand(
        String content,
        boolean autoChunk
) {
}
