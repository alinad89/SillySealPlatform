package be.kdg.sillysealplatform.common.events.platform.OwnedGame;

import be.kdg.sillysealplatform.common.events.DomainEvent;
import org.springframework.modulith.events.Externalized;

import java.time.LocalDateTime;

@Externalized("sillyseal.events::platform.ownedgame.favourite.marked.v1")
public record OwnedGameMarkedAsFavouriteEvent(
        String gameId,
        String libraryId,
        LocalDateTime eventPit
) implements DomainEvent {
    public OwnedGameMarkedAsFavouriteEvent(String gameId, String libraryId) {
       this(gameId,libraryId,LocalDateTime.now());
    }

    @Override
    public LocalDateTime eventPit() {
        return eventPit;
    }
}
