package be.kdg.sillysealplatform.platform.port.in.usecase;

import be.kdg.sillysealplatform.platform.port.in.dto.command.SetLobbyModeToPveWithMLCommand;

public interface SetLobbyModeToPveWithMLUseCase {
    void handle(SetLobbyModeToPveWithMLCommand command);
}
