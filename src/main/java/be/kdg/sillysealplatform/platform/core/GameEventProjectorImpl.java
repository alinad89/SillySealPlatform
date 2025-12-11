package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.adapter.out.SessionLinkWebSocketAdapter;
import be.kdg.sillysealplatform.platform.domain.lobby.LobbyMembership;
import be.kdg.sillysealplatform.platform.port.in.GameEventProjector;
import be.kdg.sillysealplatform.platform.port.in.command.ProjectGameEndedCommand;
import be.kdg.sillysealplatform.platform.port.in.command.ProjectGameStartedCommand;
import be.kdg.sillysealplatform.platform.port.out.LoadLobbyMembershipPort;
import be.kdg.sillysealplatform.platform.port.out.SaveLobbyMembershipPort;
import be.kdg.sillysealplatform.platform.port.out.SendSessionLinkPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@RequiredArgsConstructor
@Transactional
public class GameEventProjectorImpl implements GameEventProjector {
    private final LoadLobbyMembershipPort loadLobbyMembershipPort;
    private final List<SaveLobbyMembershipPort> saveLobbyMembershipPorts;

    @Override
    public void project(ProjectGameStartedCommand command) {
        List<LobbyMembership> memberships = loadLobbyMembershipPort.loadByLobbyId(command.lobbyId());
        memberships.forEach(m -> m.createSession(command.sessionId()));

//        memberships.forEach(m ->{
//            saveLobbyMembershipPorts.stream().filter(SessionLinkWebSocketAdapter.class::isInstance)
//                    .findFirst().orElseThrow().save(m);
//        });

        saveLobbyMembershipPorts.forEach(p -> {
                    System.out.println("ADAPTER");
                    memberships.forEach(p::save);
                    System.out.println(p.getClass().getName());
                    System.out.println("HAHA");
        }
        );
    }

    @Override
    public void project(ProjectGameEndedCommand command) {
        List<LobbyMembership> memberships = loadLobbyMembershipPort.loadByLobbyId(command.lobbyId());
        memberships.forEach(LobbyMembership::finishSession);
        saveLobbyMembershipPorts.forEach(p -> memberships.forEach(p::save));
    }
}
