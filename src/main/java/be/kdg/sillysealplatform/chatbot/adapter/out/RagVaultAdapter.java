package be.kdg.sillysealplatform.chatbot.adapter.out;

import be.kdg.sillysealplatform.chatbot.adapter.out.dto.RagVaultAddRequest;
import be.kdg.sillysealplatform.chatbot.adapter.out.dto.RagVaultAddResponse;
import be.kdg.sillysealplatform.chatbot.adapter.out.dto.RagVaultContentResponse;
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
    public RagVaultContentResponse getVaultContent() {
        log.debug("Fetching RAG vault content");

        return ragServiceClient.get()
                .uri("/api/vault")
                .retrieve()
                .body(RagVaultContentResponse.class);
    }

    @Override
    public RagVaultAddResponse addContentToVault(String content, boolean autoChunk) {
        log.debug("Updating RAG vault content (replacing old content): autoChunk={}", autoChunk);

        var request = new RagVaultAddRequest(content, autoChunk);

        return ragServiceClient.put()
                .uri("/api/vault/update")
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .body(RagVaultAddResponse.class);
    }
}
