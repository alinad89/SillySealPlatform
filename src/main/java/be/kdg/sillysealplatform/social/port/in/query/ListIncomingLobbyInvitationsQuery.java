package be.kdg.sillysealplatform.social.port.in.query;


import be.kdg.sillysealplatform.social.port.in.dto.view.LobbyInvitationView;

import java.util.List;

public interface ListIncomingLobbyInvitationsQuery {
    List<LobbyInvitationView> listForReceiver(String receiverExternalReference);
}
