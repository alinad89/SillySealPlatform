package be.kdg.sillysealplatform.platform.port.in.usecase;

import be.kdg.sillysealplatform.platform.port.in.dto.command.SetLobbyModeToPvpCommand;

public interface SetLobbyModeToPvpUseCase {
    void handle(SetLobbyModeToPvpCommand command);
}
