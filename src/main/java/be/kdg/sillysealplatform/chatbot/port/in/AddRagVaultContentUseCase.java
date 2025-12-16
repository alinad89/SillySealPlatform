package be.kdg.sillysealplatform.chatbot.port.in;

import be.kdg.sillysealplatform.chatbot.adapter.out.dto.RagVaultAddResponse;
import be.kdg.sillysealplatform.chatbot.port.in.command.AddRagContentCommand;

public interface AddRagVaultContentUseCase {
    RagVaultAddResponse addContent(AddRagContentCommand command);
}
