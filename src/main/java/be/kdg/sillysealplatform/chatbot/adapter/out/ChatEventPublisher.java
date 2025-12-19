package be.kdg.sillysealplatform.chatbot.adapter.out;

import be.kdg.sillysealplatform.chatbot.domain.Chat;
import be.kdg.sillysealplatform.chatbot.port.out.chat.SaveChatPort;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ChatEventPublisher implements SaveChatPort {

    private final ApplicationEventPublisher eventPublisher;

    @Override
    public Chat save(Chat chat) {
        chat.getEvents().forEach(eventPublisher::publishEvent);
        return chat;
    }
}
