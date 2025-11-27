package be.kdg.sillysealplatform.chatbot.domain;

public class ChatOwnershipException extends RuntimeException {
    public ChatOwnershipException(String chatId, String ownerId) {
        super("Chat " + chatId + " is not owned by " + ownerId);
    }
}
