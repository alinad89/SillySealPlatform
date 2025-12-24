package be.kdg.sillysealplatform.platform.adapter.out.publisher;

import be.kdg.sillysealplatform.platform.domain.GameLibrary;
import be.kdg.sillysealplatform.platform.port.out.SaveGameLibraryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class GameLibraryPublisher implements SaveGameLibraryPort {

    private final ApplicationEventPublisher eventPublisher;

    @Override
    public Optional<GameLibrary> save(GameLibrary gameLibrary) {
        gameLibrary.pullEvents().forEach(eventPublisher::publishEvent);
        return Optional.of(gameLibrary);
    }
}
