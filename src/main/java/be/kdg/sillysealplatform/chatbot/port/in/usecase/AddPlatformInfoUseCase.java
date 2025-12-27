package be.kdg.sillysealplatform.chatbot.port.in.usecase;

import be.kdg.sillysealplatform.chatbot.domain.PlatformInfo;
import be.kdg.sillysealplatform.chatbot.port.in.dto.view.RagVaultAddView;
import be.kdg.sillysealplatform.chatbot.port.in.dto.command.AddRagContentCommand;

public interface AddPlatformInfoUseCase {
    PlatformInfo handle(AddRagContentCommand command);
}
