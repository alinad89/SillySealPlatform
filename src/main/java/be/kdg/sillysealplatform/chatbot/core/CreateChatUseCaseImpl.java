package be.kdg.sillysealplatform.chatbot.core;

import be.kdg.sillysealplatform.chatbot.domain.Chat;
import be.kdg.sillysealplatform.chatbot.port.in.CreateChatUseCase;
import be.kdg.sillysealplatform.chatbot.port.in.command.CreateChatCommand;
import be.kdg.sillysealplatform.chatbot.port.out.chat.SaveChatPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CreateChatUseCaseImpl implements CreateChatUseCase {
    private final List<SaveChatPort> saveChatPort;

    @Override
    public Chat handle(CreateChatCommand command) {
        var chat = Chat.create(command.user(), command.messageContent());
        saveChatPort.forEach(p -> p.save(chat));
        return chat;
    }
}
