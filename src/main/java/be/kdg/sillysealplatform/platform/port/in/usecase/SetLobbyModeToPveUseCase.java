package be.kdg.sillysealplatform.platform.port.in.usecase;

import be.kdg.sillysealplatform.platform.port.in.dto.command.SetLobbyModeToPveCommand;

@Deprecated
public interface SetLobbyModeToPveUseCase {
    void handle(SetLobbyModeToPveCommand command);
}
