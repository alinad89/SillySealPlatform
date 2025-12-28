package be.kdg.sillysealplatform.social.port.in.usecase;

import be.kdg.sillysealplatform.social.port.in.dto.command.AcceptLobbyInvitationCommand;

public interface AcceptLobbyInvitationUseCase {
    void handle(AcceptLobbyInvitationCommand command);
}
