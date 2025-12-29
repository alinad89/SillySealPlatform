package be.kdg.sillysealplatform.chatbot.port.in.usecase;

import be.kdg.sillysealplatform.chatbot.port.in.dto.command.EditPlatformInfoCommand;

public interface EditPlatformInfoUseCase {
    void handle(EditPlatformInfoCommand command);
}
