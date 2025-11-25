package be.kdg.sillysealplatform.chatbot.adapter.in.listener;

import be.kdg.sillysealplatform.chatbot.domain.value.id.ChatId;
import be.kdg.sillysealplatform.chatbot.port.in.ProjectChatbotMessageUseCase;
import be.kdg.sillysealplatform.chatbot.port.in.command.ProjectChatbotMessageCommand;
import be.kdg.sillysealplatform.common.events.chatbot.MessageFromChatbotSentEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MessageFromChatbotEventListener {

    private final ProjectChatbotMessageUseCase projectChatbotMessageUseCase;

    @EventListener
    public void onMessageFromChatbotSent(MessageFromChatbotSentEvent event) {
        var command = new ProjectChatbotMessageCommand(
                new ChatId(event.chatId()),
                event.chatName(),
                event.text()
        );

        projectChatbotMessageUseCase.project(command);
    }
}
