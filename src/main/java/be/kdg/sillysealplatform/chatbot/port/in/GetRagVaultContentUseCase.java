package be.kdg.sillysealplatform.chatbot.port.in;

import be.kdg.sillysealplatform.chatbot.core.view.RagVaultContentView;

public interface GetRagVaultContentUseCase {
    RagVaultContentView getVaultContent();
}
