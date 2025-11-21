package be.kdg.sillysealplatform.chatbot.adapter.in.request;

public record EditPlatformRequest(
        String gameplayInfo,
        String navigationInfo,
        String accountManagement
) {
}
