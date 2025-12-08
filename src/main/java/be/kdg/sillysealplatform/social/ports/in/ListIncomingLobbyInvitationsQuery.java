package be.kdg.sillysealplatform.social.ports.in;


import be.kdg.sillysealplatform.social.ports.in.view.LobbyInvitationView;

import java.util.List;

public interface ListIncomingLobbyInvitationsQuery {
    List<LobbyInvitationView> listForReceiver(String receiverExternalReference);
}