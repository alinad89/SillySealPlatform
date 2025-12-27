package be.kdg.sillysealplatform.chatbot.adapter.out.chatbotservice;

import be.kdg.sillysealplatform.chatbot.adapter.out.chatbotservice.dto.RagVaultAddRequest;
import be.kdg.sillysealplatform.chatbot.adapter.out.chatbotservice.dto.RagVaultAddResponse;
import be.kdg.sillysealplatform.chatbot.domain.PlatformInfo;
import be.kdg.sillysealplatform.chatbot.port.out.platform.SavePlatformInfoPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
@Slf4j
public class SavePlatformInfoRestAdapter implements SavePlatformInfoPort {

    private final RestClient ragServiceClient;


    @Override
    public PlatformInfo save(PlatformInfo platformInfo) {
//        log.debug("Updating RAG vault content (replacing old content): autoChunk={}", );

//        var request = new RagVaultAddRequest(platformInfo.getContent(), autoChunk);
//
//        var response = ragServiceClient.put()
//                .uri("/api/vault/update")
//                .contentType(MediaType.APPLICATION_JSON)
//                .body(request)
//                .retrieve()
//                .body(RagVaultAddResponse.class);
//        var rag = PlatformInfo.getInstance();
//        rag.replaceRagVaultContent(response.message());
        return PlatformInfo.getInstance();
    }
}
