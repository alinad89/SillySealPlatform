package be.kdg.sillysealplatform.chatbot.port.in.query;

import be.kdg.sillysealplatform.chatbot.domain.PlatformInfo;

@Deprecated
public interface GetPlatformQuery {
    PlatformInfo handle();
}
