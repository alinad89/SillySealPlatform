package be.kdg.sillysealplatform.platform.port.out;

import be.kdg.sillysealplatform.platform.domain.lobby.LobbyMembership;

public interface SendSessionLinkPort {
    void sendSessionLink(LobbyMembership membership);
    void sendFinishSessionSignal(LobbyMembership membership);
}
