package be.kdg.sillysealplatform.platform.port.in;

import be.kdg.sillysealplatform.platform.port.in.command.SetLobbyModeToPvpCommand;

public interface SetLobbyModeToPvpUseCase {
    void handle(SetLobbyModeToPvpCommand command);
}
