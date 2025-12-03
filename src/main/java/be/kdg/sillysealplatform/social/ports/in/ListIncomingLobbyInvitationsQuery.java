package be.kdg.sillysealplatform.social.ports.in;


import be.kdg.sillysealplatform.social.ports.in.view.LobbyInvitationView;

import java.util.List;
import java.util.UUID;

public interface ListIncomingLobbyInvitationsQuery {
    List<LobbyInvitationView> listForReceiver(UUID receiverId);
}