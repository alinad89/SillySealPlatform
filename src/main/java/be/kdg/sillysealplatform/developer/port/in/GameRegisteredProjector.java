package be.kdg.sillysealplatform.developer.port.in;

import be.kdg.sillysealplatform.developer.port.in.command.RegisteredGameCommand;

public interface GameRegisteredProjector {
    void project(RegisteredGameCommand command);
}
