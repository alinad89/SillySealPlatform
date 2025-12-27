package be.kdg.sillysealplatform.social.port.in;

import be.kdg.sillysealplatform.social.domain.LobbyInvitation;
import be.kdg.sillysealplatform.social.port.in.command.SendLobbyInvitationCommand;

public interface SendLobbyInvitationUseCase {
    LobbyInvitation handle(SendLobbyInvitationCommand command);
}