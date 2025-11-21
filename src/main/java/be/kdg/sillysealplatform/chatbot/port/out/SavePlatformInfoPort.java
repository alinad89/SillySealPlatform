package be.kdg.sillysealplatform.chatbot.port.out;

import be.kdg.sillysealplatform.chatbot.domain.PlatformInfo;

public interface SavePlatformInfoPort {
    PlatformInfo save(PlatformInfo platformInfo);
}
