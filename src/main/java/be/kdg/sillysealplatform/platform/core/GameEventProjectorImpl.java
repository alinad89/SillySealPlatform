package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.adapter.out.SessionLinkWebSocketAdapter;
import be.kdg.sillysealplatform.platform.domain.history.ResultRetrievalFilteringStrategyFactory;
import be.kdg.sillysealplatform.platform.domain.lobby.LobbyMembership;
import be.kdg.sillysealplatform.platform.port.in.GameEventProjector;
import be.kdg.sillysealplatform.platform.port.in.command.ProjectGameEndedCommand;
import be.kdg.sillysealplatform.platform.port.in.command.ProjectGameStartedCommand;
import be.kdg.sillysealplatform.platform.port.out.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
@Transactional
public class GameEventProjectorImpl implements GameEventProjector {
    private final LoadLobbyMembershipPort loadLobbyMembershipPort;
    private final List<SaveLobbyMembershipPort> saveLobbyMembershipPorts;
    private final LoadGameHistoryPort loadGameHistoryPort;
    private final SaveGameHistoryPort saveGameHistoryPort;

    @Override
    public void project(ProjectGameStartedCommand command) {
        List<LobbyMembership> memberships = loadLobbyMembershipPort.loadByLobbyId(command.lobbyId());
        memberships.forEach(m -> m.createSession(command.sessionId()));
        saveLobbyMembershipPorts.forEach(p -> {
                    memberships.forEach(p::save);
        }
        );
    }

    @Override
    public void project(ProjectGameEndedCommand command) {
        List<LobbyMembership> memberships = loadLobbyMembershipPort.loadByLobbyId(command.lobbyId());
        memberships.forEach(m -> {
            var loadedGameHistory = loadGameHistoryPort.loadByGameId(m.getLobby().getGame().id(), m.getMember().getId());
            var strategy = m.getLobby().getGame().external() ?
                    ResultRetrievalFilteringStrategyFactory.external() :
                    ResultRetrievalFilteringStrategyFactory.selfHosted();
            loadedGameHistory.addSession(command
                    .sessionResults()
                    .stream()
                    .filter(r -> strategy.filter(r,m)).findFirst().orElseThrow()
                    .result());
            log.debug("Saving game history for {}", m.getMember().getId().id().toString());
            saveGameHistoryPort.save(loadedGameHistory);
        });
        memberships.forEach(LobbyMembership::finishSession);
        saveLobbyMembershipPorts.forEach(p -> memberships.forEach(p::save));
    }
}
