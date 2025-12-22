package be.kdg.sillysealplatform.platform.port.in;

import be.kdg.sillysealplatform.platform.port.in.command.SetLobbyModeToPveWithMLCommand;

public interface SetLobbyModeToPveWithMLUseCase {
    void handle(SetLobbyModeToPveWithMLCommand command);
}
