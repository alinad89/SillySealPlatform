package be.kdg.sillysealplatform.chatbot.port.in.command;

public record EditPlatformInfoCommand(
        String gameplayInfo,
        String navigationInfo,
        String accountManagement
) {
}
