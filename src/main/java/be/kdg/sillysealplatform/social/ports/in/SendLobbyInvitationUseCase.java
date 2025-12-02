package be.kdg.sillysealplatform.social.ports.in;

import be.kdg.sillysealplatform.social.domain.LobbyInvitation;
import be.kdg.sillysealplatform.social.ports.in.command.SendLobbyInvitationCommand;

public interface SendLobbyInvitationUseCase {
    LobbyInvitation handle(SendLobbyInvitationCommand command);
}