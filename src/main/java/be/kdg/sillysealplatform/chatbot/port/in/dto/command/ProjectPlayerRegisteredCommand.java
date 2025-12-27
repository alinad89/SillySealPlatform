package be.kdg.sillysealplatform.chatbot.port.in.dto.command;

import be.kdg.sillysealplatform.chatbot.domain.value.id.UserId;

public record ProjectPlayerRegisteredCommand(
        UserId id,
        String username
) {
}
