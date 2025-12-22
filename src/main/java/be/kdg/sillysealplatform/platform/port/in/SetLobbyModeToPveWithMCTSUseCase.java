package be.kdg.sillysealplatform.platform.port.in;

import be.kdg.sillysealplatform.platform.port.in.command.SetLobbyModeToPveWithMCTSCommand;

public interface SetLobbyModeToPveWithMCTSUseCase {
    void handle(SetLobbyModeToPveWithMCTSCommand command);
}
