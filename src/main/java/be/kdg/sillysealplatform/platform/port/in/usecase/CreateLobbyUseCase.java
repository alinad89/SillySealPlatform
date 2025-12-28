package be.kdg.sillysealplatform.platform.port.in.usecase;

import be.kdg.sillysealplatform.platform.domain.lobby.Lobby;
import be.kdg.sillysealplatform.platform.port.in.dto.command.CreateLobbyCommand;

public interface CreateLobbyUseCase {
    Lobby handle(CreateLobbyCommand command);
}
