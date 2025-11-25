package be.kdg.sillysealplatform.common.events.chatbot;

import be.kdg.sillysealplatform.common.events.DomainEvent;
import org.springframework.modulith.events.Externalized;

import java.time.LocalDateTime;

@Externalized("sillyseal.events::chatbot.platform.info.sent.v1")
public record PlatformInfoSentEvent(
        String gameplayInfo,
        String navigationInfo,
        String accountManagementInfo,
        LocalDateTime timestamp
) implements DomainEvent {

    public PlatformInfoSentEvent(String gameplayInfo, String navigationInfo, String accountManagementInfo) {
        this(gameplayInfo, navigationInfo, accountManagementInfo, LocalDateTime.now());
    }

    @Override
    public LocalDateTime eventPit() {
        return timestamp;
    }
}
