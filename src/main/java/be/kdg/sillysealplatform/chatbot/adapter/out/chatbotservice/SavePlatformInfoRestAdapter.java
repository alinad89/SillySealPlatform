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
        var concatenatedContent = String.join(" ", platformInfo.getContent());
        var request = new RagVaultAddRequest(concatenatedContent, platformInfo.isAutoChunk());

        var response = ragServiceClient.put()
                .uri("/api/vault/update")
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .body(RagVaultAddResponse.class);
        return PlatformInfo.getInstance();
    }
}
