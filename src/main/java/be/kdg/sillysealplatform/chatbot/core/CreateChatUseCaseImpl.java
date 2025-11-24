package be.kdg.sillysealplatform.chatbot.core;

import be.kdg.sillysealplatform.chatbot.domain.Chat;
import be.kdg.sillysealplatform.chatbot.port.in.CreateChatUseCase;
import be.kdg.sillysealplatform.chatbot.port.in.command.CreateChatCommand;
import be.kdg.sillysealplatform.chatbot.port.out.LoadUserPort;
import be.kdg.sillysealplatform.chatbot.port.out.SaveChatPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateChatUseCaseImpl implements CreateChatUseCase {
    private final SaveChatPort saveChatPort;
    private final LoadUserPort loadUserPort;

    @Override
    public Chat handle(CreateChatCommand command) {
        var chat = Chat.create(loadUserPort.findById(command.user()), command.messageContent());
        return saveChatPort.save(chat);
    }
}
