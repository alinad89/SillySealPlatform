package be.kdg.sillysealplatform.chatbot.port.in.command;

import java.util.UUID;

public record CreateChatCommand(
        UUID user,
        String messageContent
) {
}
