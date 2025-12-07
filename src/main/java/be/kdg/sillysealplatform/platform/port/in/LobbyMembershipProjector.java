package be.kdg.sillysealplatform.platform.port.in;

import be.kdg.sillysealplatform.platform.port.in.command.ProjectPlayerJoinedLobbyCommand;

public interface LobbyMembershipProjector {
    void project(ProjectPlayerJoinedLobbyCommand command);
}
