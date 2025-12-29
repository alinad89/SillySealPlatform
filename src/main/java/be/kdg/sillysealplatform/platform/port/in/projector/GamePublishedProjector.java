package be.kdg.sillysealplatform.platform.port.in.projector;

import be.kdg.sillysealplatform.platform.port.in.dto.command.RegisterGameCommand;

public interface GamePublishedProjector {
    void project(RegisterGameCommand command);
}
