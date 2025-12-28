package be.kdg.sillysealplatform.platform.port.in.query;

import be.kdg.sillysealplatform.platform.port.in.dto.view.MyLobbyView;

public interface GetMyLobbyQuery {
    MyLobbyView getMyLobby(String playerSub);
}
