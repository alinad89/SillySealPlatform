package be.kdg.sillysealplatform.social.port.in;


import be.kdg.sillysealplatform.social.port.in.view.LobbyInvitationView;

import java.util.List;

public interface ListIncomingLobbyInvitationsQuery {
    List<LobbyInvitationView> listForReceiver(String receiverExternalReference);
}