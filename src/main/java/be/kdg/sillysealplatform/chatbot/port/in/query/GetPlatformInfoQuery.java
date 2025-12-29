package be.kdg.sillysealplatform.chatbot.port.in.query;

import be.kdg.sillysealplatform.chatbot.domain.PlatformInfo;

public interface GetPlatformInfoQuery {
    PlatformInfo handle();
}
