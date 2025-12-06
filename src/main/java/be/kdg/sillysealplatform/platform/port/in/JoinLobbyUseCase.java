package be.kdg.sillysealplatform.platform.port.in;

import be.kdg.sillysealplatform.platform.port.in.command.JoinLobbyCommand;

public interface JoinLobbyUseCase {
    void handle(JoinLobbyCommand command);
}
