package be.kdg.sillysealplatform.platform.port.in;

import be.kdg.sillysealplatform.platform.port.in.command.RegisterGameCommand;

public interface GamePublishedProjector {
    void project(RegisterGameCommand command);
}
