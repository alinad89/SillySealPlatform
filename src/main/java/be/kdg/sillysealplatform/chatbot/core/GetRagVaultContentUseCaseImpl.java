package be.kdg.sillysealplatform.chatbot.core;

import be.kdg.sillysealplatform.chatbot.adapter.out.chatbotservice.dto.RagVaultContentResponse;
import be.kdg.sillysealplatform.chatbot.port.out.rag.RagVaultPort;
import be.kdg.sillysealplatform.chatbot.port.in.GetRagVaultContentUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetRagVaultContentUseCaseImpl implements GetRagVaultContentUseCase {

    private final RagVaultPort ragVaultPort;

    @Override
    public RagVaultContentResponse getVaultContent() {
        return ragVaultPort.getVaultContent();
    }
}
