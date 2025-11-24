package be.kdg.sillysealplatform.chatbot.core;

import be.kdg.sillysealplatform.chatbot.domain.Chat;
import be.kdg.sillysealplatform.chatbot.port.in.CreateChatUseCase;
import be.kdg.sillysealplatform.chatbot.port.in.command.CreateChatCommand;
import be.kdg.sillysealplatform.chatbot.port.out.SaveChatPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateChatUseCaseImpl implements CreateChatUseCase {
    private final SaveChatPort saveChatPort;

    @Override
    public Chat handle(CreateChatCommand command) {
        var chat = Chat.create(command.user(), command.messageContent());
        return saveChatPort.save(chat);
    }
}
