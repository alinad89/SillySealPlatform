package be.kdg.sillysealplatform.social.port.out.lobbyInvitation;

import be.kdg.sillysealplatform.social.domain.LobbyInvitation;

public interface SaveLobbyInvitationPort {
    LobbyInvitation save(LobbyInvitation lobbyInvitation);
}
