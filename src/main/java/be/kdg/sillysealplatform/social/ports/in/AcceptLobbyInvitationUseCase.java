package be.kdg.sillysealplatform.social.ports.in;

import be.kdg.sillysealplatform.social.ports.in.command.AcceptLobbyInvitationCommand;

public interface AcceptLobbyInvitationUseCase {
    void handle(AcceptLobbyInvitationCommand command);
}