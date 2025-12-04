package be.kdg.sillysealplatform.platform.core;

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
    private final SendSessionLinkPort sendSessionLinkPort;

    @Override
    public void project(ProjectGameStartedCommand command) {
        var membership = loadLobbyMembershipPort.loadByLobbyId(command.lobbyId());
        membership.createSession(command.sessionId());
        saveLobbyMembershipPorts.forEach(p -> p.save(membership));
        sendSessionLinkPort.sendSessionLink(membership);
    }

    @Override
    public void project(ProjectGameEndedCommand command) {
        var membership = loadLobbyMembershipPort.loadByLobbyId(command.lobbyId());
        membership.finishSession();
        sendSessionLinkPort.sendFinishSessionSignal(membership);
    }
}
