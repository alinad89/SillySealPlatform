package be.kdg.sillysealplatform.chatbot.adapter.out.chatbotservice;

import be.kdg.sillysealplatform.chatbot.adapter.out.chatbotservice.dto.RagVaultContentResponse;
import be.kdg.sillysealplatform.chatbot.domain.PlatformInfo;
import be.kdg.sillysealplatform.chatbot.port.out.platform.LoadPlatformInfoPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@Slf4j
@RequiredArgsConstructor
public class LoadPlatformInfoRestAdapter implements LoadPlatformInfoPort {
    private final RestClient ragServiceClient;

    @Override
    public PlatformInfo load() {
        log.debug("Fetching RAG vault content");
        var response = ragServiceClient.get()
                .uri("/api/vault")
                .retrieve()
                .body(RagVaultContentResponse.class);
        if (response == null) {
            throw new RuntimeException("Response failed");
        }
        var rag = PlatformInfo.getInstance();
        rag.replaceRagVaultContent(response.content());
        rag.updateTotalChunks(response.totalChunks());
        return rag;
    }
}
