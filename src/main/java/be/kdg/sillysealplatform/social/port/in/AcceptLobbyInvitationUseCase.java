package be.kdg.sillysealplatform.social.port.in;

import be.kdg.sillysealplatform.social.port.in.command.AcceptLobbyInvitationCommand;

public interface AcceptLobbyInvitationUseCase {
    void handle(AcceptLobbyInvitationCommand command);
}