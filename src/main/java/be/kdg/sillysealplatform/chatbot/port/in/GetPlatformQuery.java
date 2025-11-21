package be.kdg.sillysealplatform.chatbot.port.in;

import be.kdg.sillysealplatform.chatbot.domain.PlatformInfo;

public interface GetPlatformQuery {
    PlatformInfo handle();
}
