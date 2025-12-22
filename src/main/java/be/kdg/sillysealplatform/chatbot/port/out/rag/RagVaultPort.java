package be.kdg.sillysealplatform.chatbot.port.out.rag;

import be.kdg.sillysealplatform.chatbot.adapter.out.dto.RagVaultAddResponse;
import be.kdg.sillysealplatform.chatbot.adapter.out.dto.RagVaultContentResponse;

public interface RagVaultPort {
    RagVaultContentResponse getVaultContent();
    RagVaultAddResponse addContentToVault(String content, boolean autoChunk);
}
