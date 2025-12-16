package be.kdg.sillysealplatform.platform.port.in;

import be.kdg.sillysealplatform.platform.port.in.command.SetLobbyModeToPveCommand;

public interface SetLobbyModeToPveUseCase {
    void handle(SetLobbyModeToPveCommand command);
}
