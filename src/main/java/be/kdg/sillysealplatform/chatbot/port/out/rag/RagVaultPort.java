package be.kdg.sillysealplatform.chatbot.port.out.rag;

import be.kdg.sillysealplatform.chatbot.port.in.dto.view.RagVaultAddView;
import be.kdg.sillysealplatform.chatbot.port.in.dto.view.RagVaultContentView;

public interface RagVaultPort {
    RagVaultContentView getVaultContent();
    RagVaultAddView addContentToVault(String content, boolean autoChunk);
}
