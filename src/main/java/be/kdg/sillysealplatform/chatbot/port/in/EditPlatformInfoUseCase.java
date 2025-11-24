package be.kdg.sillysealplatform.chatbot.port.in;

import be.kdg.sillysealplatform.chatbot.port.in.command.EditPlatformInfoCommand;

public interface EditPlatformInfoUseCase {
    void handle(EditPlatformInfoCommand command);
}
