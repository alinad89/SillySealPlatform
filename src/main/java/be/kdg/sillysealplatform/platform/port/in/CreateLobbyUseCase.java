package be.kdg.sillysealplatform.platform.port.in;

import be.kdg.sillysealplatform.platform.domain.lobby.Lobby;
import be.kdg.sillysealplatform.platform.port.in.command.CreateLobbyCommand;

public interface CreateLobbyUseCase {
    Lobby handle(CreateLobbyCommand command);
}
