package be.kdg.sillysealplatform.chatbot.port.in;

import be.kdg.sillysealplatform.chatbot.core.view.RagVaultAddView;
import be.kdg.sillysealplatform.chatbot.port.in.command.AddRagContentCommand;

public interface AddRagVaultContentUseCase {
    RagVaultAddView addContent(AddRagContentCommand command);
}
