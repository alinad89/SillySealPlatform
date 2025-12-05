package be.kdg.sillysealplatform.platform.port.in;

import be.kdg.sillysealplatform.platform.port.in.command.ProjectGameEndedCommand;
import be.kdg.sillysealplatform.platform.port.in.command.ProjectGameStartedCommand;

public interface GameEventProjector {
    void project(ProjectGameStartedCommand command);
    void project(ProjectGameEndedCommand command);
}
