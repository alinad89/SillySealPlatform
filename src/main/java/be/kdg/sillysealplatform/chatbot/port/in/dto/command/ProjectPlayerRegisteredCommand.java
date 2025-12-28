package be.kdg.sillysealplatform.chatbot.port.in.dto.command;

import be.kdg.sillysealplatform.chatbot.domain.value.id.UserId;
import be.kdg.sillysealplatform.chatbot.domain.value.id.ExternalUserReference;

public record ProjectPlayerRegisteredCommand(
        UserId id,
        ExternalUserReference externalReference,
        String username
) {
}
