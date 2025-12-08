package be.kdg.sillysealplatform.chessanticorruption.adapter.in;

import be.kdg.sillysealplatform.chessanticorruption.port.in.LobbyReadyProjector;
import be.kdg.sillysealplatform.common.events.platform.LobbyIsReadyForExternalGameEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LobbyReadyListener {

    private final LobbyReadyProjector projector;

    @EventListener
    public void on(LobbyIsReadyForExternalGameEvent event) {
        projector.project(event.lobbyId(), event.players());
    }
}
