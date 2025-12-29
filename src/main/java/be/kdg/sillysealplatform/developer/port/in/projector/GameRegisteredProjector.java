package be.kdg.sillysealplatform.developer.port.in.projector;

import be.kdg.sillysealplatform.developer.port.in.dto.command.RegisteredGameCommand;

public interface GameRegisteredProjector {
    void project(RegisteredGameCommand command);
}
