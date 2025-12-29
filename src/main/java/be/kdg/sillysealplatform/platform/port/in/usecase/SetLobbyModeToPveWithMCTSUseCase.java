package be.kdg.sillysealplatform.platform.port.in.usecase;

import be.kdg.sillysealplatform.platform.port.in.dto.command.SetLobbyModeToPveWithMCTSCommand;

public interface SetLobbyModeToPveWithMCTSUseCase {
    void handle(SetLobbyModeToPveWithMCTSCommand command);
}
