package be.kdg.sillysealplatform.platform.port.in;

import be.kdg.sillysealplatform.platform.port.in.command.ProjectLobbyInvitationAcceptedCommand;

public interface LobbyInvitationAcceptedProjector {
    void project(ProjectLobbyInvitationAcceptedCommand command);
}
