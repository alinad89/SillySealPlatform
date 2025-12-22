package be.kdg.sillysealplatform.chatbot.core;

import be.kdg.sillysealplatform.chatbot.domain.PlatformInfo;
import be.kdg.sillysealplatform.chatbot.port.in.GetPlatformQuery;
import be.kdg.sillysealplatform.chatbot.port.out.platform.LoadPlatformInfoPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GetPlatformQueryImpl implements GetPlatformQuery {
    private final LoadPlatformInfoPort loadPlatformInfoPort;

    @Override
    public PlatformInfo handle() {
        return loadPlatformInfoPort.load();
    }
}
