package be.kdg.sillysealplatform.chatbot.adapter.out.ws;

import be.kdg.sillysealplatform.chatbot.domain.Chat;
import be.kdg.sillysealplatform.chatbot.port.out.chat.SaveChatPort;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ChatWebSocketAdapter implements SaveChatPort {
    private final SimpMessagingTemplate messagingTemplate;

    @Override
    public Chat save(Chat chat) {
        var messages = chat.getMessages();
        if (messages.isEmpty()) {
            return chat;
        }

        var latestMessage = messages.getLast();
        var destination = "/topic/chats/%s".formatted(chat.getChatId().id().toString());
        messagingTemplate.convertAndSend(destination, latestMessage);
        return chat;
    }
}
