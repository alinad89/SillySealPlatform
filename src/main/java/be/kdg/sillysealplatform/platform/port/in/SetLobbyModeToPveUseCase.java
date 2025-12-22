package be.kdg.sillysealplatform.platform.port.in;

import be.kdg.sillysealplatform.platform.port.in.command.SetLobbyModeToPveCommand;

@Deprecated
public interface SetLobbyModeToPveUseCase {
    void handle(SetLobbyModeToPveCommand command);
}
