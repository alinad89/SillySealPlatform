package be.kdg.sillysealplatform.platform.port.in.projector;

import be.kdg.sillysealplatform.platform.port.in.dto.command.ProjectPlayerJoinedLobbyCommand;

public interface LobbyMembershipProjector {
    void project(ProjectPlayerJoinedLobbyCommand command);
}
