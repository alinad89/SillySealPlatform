package be.kdg.sillysealplatform.social.ports.out.lobbyInvitation;

import be.kdg.sillysealplatform.social.domain.LobbyInvitation;
import be.kdg.sillysealplatform.social.domain.ids.LobbyInvitationId;

import java.util.List;
import java.util.Optional;

public interface LoadLobbyInvitationPort {
    Optional<LobbyInvitation> findById(LobbyInvitationId id);
    List<LobbyInvitation> findAll();
}
