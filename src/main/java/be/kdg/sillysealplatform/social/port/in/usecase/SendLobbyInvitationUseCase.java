package be.kdg.sillysealplatform.social.port.in.usecase;

import be.kdg.sillysealplatform.social.domain.LobbyInvitation;
import be.kdg.sillysealplatform.social.port.in.dto.command.SendLobbyInvitationCommand;

public interface SendLobbyInvitationUseCase {
    LobbyInvitation handle(SendLobbyInvitationCommand command);
}
