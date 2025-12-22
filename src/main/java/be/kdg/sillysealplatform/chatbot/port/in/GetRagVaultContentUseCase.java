package be.kdg.sillysealplatform.chatbot.port.in;

import be.kdg.sillysealplatform.chatbot.adapter.out.dto.RagVaultContentResponse;

public interface GetRagVaultContentUseCase {
    RagVaultContentResponse getVaultContent();
}
