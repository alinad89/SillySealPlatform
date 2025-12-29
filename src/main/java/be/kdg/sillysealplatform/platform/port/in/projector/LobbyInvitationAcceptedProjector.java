package be.kdg.sillysealplatform.platform.port.in.projector;

import be.kdg.sillysealplatform.platform.port.in.dto.command.ProjectLobbyInvitationAcceptedCommand;

public interface LobbyInvitationAcceptedProjector {
    void project(ProjectLobbyInvitationAcceptedCommand command);
}
