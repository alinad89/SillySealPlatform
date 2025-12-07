package be.kdg.sillysealplatform.platform.port.in;

import be.kdg.sillysealplatform.platform.port.in.view.MyLobbyView;

public interface GetMyLobbyQuery {
    MyLobbyView getMyLobby(String playerSub);
}
