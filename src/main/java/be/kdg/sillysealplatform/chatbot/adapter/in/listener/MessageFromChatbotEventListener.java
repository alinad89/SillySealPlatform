package be.kdg.sillysealplatform.chatbot.adapter.in.listener;

import be.kdg.sillysealplatform.chatbot.domain.value.id.ChatId;
import be.kdg.sillysealplatform.chatbot.port.in.ChatbotMessageProjector;
import be.kdg.sillysealplatform.chatbot.port.in.command.ProjectChatbotMessageCommand;
import be.kdg.sillysealplatform.common.events.chatbot.MessageFromChatbotSentEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import static be.kdg.sillysealplatform.config.RabbitMQSetup.CHATBOT_MESSAGE_SENT_QUEUE;

@Component
@RequiredArgsConstructor
public class MessageFromChatbotEventListener {

    private final ChatbotMessageProjector chatbotMessageProjector;

    @RabbitListener(queues = CHATBOT_MESSAGE_SENT_QUEUE)
    @EventListener
    public void onMessageFromChatbotSent(MessageFromChatbotSentEvent event) {
        var command = new ProjectChatbotMessageCommand(
                new ChatId(event.chatId()),
                event.chatName(),
                event.text()
        );

        chatbotMessageProjector.project(command);
    }
}
