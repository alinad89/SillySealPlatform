package be.kdg.sillysealplatform.chatbot.core.query.rag;

import be.kdg.sillysealplatform.chatbot.domain.PlatformInfo;
import be.kdg.sillysealplatform.chatbot.port.in.dto.view.RagVaultContentView;
import be.kdg.sillysealplatform.chatbot.port.out.platform.LoadPlatformInfoPort;
import be.kdg.sillysealplatform.chatbot.port.in.query.GetPlatformInfoQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GetPlatformInfoQueryImpl implements GetPlatformInfoQuery {

    private final LoadPlatformInfoPort loadPlatformInfoPort;

    @Override
    public PlatformInfo handle() {
        return loadPlatformInfoPort.load();
    }
}
