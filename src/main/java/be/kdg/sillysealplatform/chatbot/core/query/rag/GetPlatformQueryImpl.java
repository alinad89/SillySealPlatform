package be.kdg.sillysealplatform.chatbot.core.query.rag;

import be.kdg.sillysealplatform.chatbot.domain.PlatformInfo;
import be.kdg.sillysealplatform.chatbot.port.in.query.GetPlatformQuery;
import be.kdg.sillysealplatform.chatbot.port.out.platform.LoadPlatformInfoPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
@Deprecated
public class GetPlatformQueryImpl implements GetPlatformQuery {
    private final LoadPlatformInfoPort loadPlatformInfoPort;

    @Override
    public PlatformInfo handle() {
        return loadPlatformInfoPort.load();
    }
}
