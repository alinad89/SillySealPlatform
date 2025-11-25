package be.kdg.sillysealplatform.common.events.chatbot;

import be.kdg.sillysealplatform.common.events.DomainEvent;
import org.springframework.modulith.events.Externalized;

import java.time.LocalDateTime;

@Externalized("sillyseal.events::chatbot.platform.info.updated.v1")
public record PlatformInfoUpdatedEvent(
        String gameplayInfo,
        String navigationInfo,
        String accountManagementInfo,
        LocalDateTime timestamp
) implements DomainEvent {

    public PlatformInfoUpdatedEvent(String gameplayInfo, String navigationInfo, String accountManagementInfo) {
        this(gameplayInfo, navigationInfo, accountManagementInfo, LocalDateTime.now());
    }

    @Override
    public LocalDateTime eventPit() {
        return timestamp;
    }
}
