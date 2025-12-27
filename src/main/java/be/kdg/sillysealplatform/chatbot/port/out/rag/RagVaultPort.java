package be.kdg.sillysealplatform.chatbot.port.out.rag;

import be.kdg.sillysealplatform.chatbot.core.view.RagVaultAddView;
import be.kdg.sillysealplatform.chatbot.core.view.RagVaultContentView;

public interface RagVaultPort {
    RagVaultContentView getVaultContent();
    RagVaultAddView addContentToVault(String content, boolean autoChunk);
}
