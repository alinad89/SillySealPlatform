package be.kdg.sillysealplatform.chatbot.port.in.dto.command;

public record EditPlatformInfoCommand(
        String gameplayInfo,
        String navigationInfo,
        String accountManagement
) {
}
