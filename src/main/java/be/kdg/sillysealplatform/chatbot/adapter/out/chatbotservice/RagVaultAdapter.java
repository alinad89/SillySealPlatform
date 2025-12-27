package be.kdg.sillysealplatform.chatbot.adapter.out.chatbotservice;

import be.kdg.sillysealplatform.chatbot.adapter.out.chatbotservice.dto.RagVaultAddRequest;
import be.kdg.sillysealplatform.chatbot.adapter.out.chatbotservice.dto.RagVaultAddResponse;
import be.kdg.sillysealplatform.chatbot.adapter.out.chatbotservice.dto.RagVaultContentResponse;
import be.kdg.sillysealplatform.chatbot.core.view.RagVaultAddView;
import be.kdg.sillysealplatform.chatbot.core.view.RagVaultContentView;
import be.kdg.sillysealplatform.chatbot.port.out.rag.RagVaultPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
@Slf4j
public class RagVaultAdapter implements RagVaultPort {
    private final RestClient ragServiceClient;

    @Override
    public RagVaultContentView getVaultContent() {
        log.debug("Fetching RAG vault content");

        var response = ragServiceClient.get()
                .uri("/api/vault")
                .retrieve()
                .body(RagVaultContentResponse.class);
        if (response == null) {
            return null;
        }
        return new RagVaultContentView(response.content(), response.totalChunks());
    }

    @Override
    public RagVaultAddView addContentToVault(String content, boolean autoChunk) {
        log.debug("Updating RAG vault content (replacing old content): autoChunk={}", autoChunk);

        var request = new RagVaultAddRequest(content, autoChunk);

        var response = ragServiceClient.put()
                .uri("/api/vault/update")
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .body(RagVaultAddResponse.class);
        if (response == null) {
            return null;
        }
        return new RagVaultAddView(response.chunksAdded(), response.message());
    }
}
