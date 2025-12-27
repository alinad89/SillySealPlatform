package be.kdg.sillysealplatform.chatbot.core;

import be.kdg.sillysealplatform.chatbot.core.view.RagVaultAddView;
import be.kdg.sillysealplatform.chatbot.port.out.rag.RagVaultPort;
import be.kdg.sillysealplatform.chatbot.port.in.AddRagVaultContentUseCase;
import be.kdg.sillysealplatform.chatbot.port.in.command.AddRagContentCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AddRagVaultContentUseCaseImpl implements AddRagVaultContentUseCase {

    private final RagVaultPort ragVaultPort;

    @Override
    public RagVaultAddView addContent(AddRagContentCommand command) {
        return ragVaultPort.addContentToVault(command.content(), command.autoChunk());
    }
}
