package be.kdg.sillysealplatform.developer.ports.in;

import be.kdg.sillysealplatform.developer.ports.in.command.RegisteredGameCommand;

public interface GameRegisteredProjector {
    void project(RegisteredGameCommand command);
}
