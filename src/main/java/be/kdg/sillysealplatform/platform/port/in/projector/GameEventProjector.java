package be.kdg.sillysealplatform.platform.port.in.projector;

import be.kdg.sillysealplatform.platform.port.in.dto.command.ProjectGameEndedCommand;
import be.kdg.sillysealplatform.platform.port.in.dto.command.ProjectGameStartedCommand;

public interface GameEventProjector {
    void project(ProjectGameStartedCommand command);
    void project(ProjectGameEndedCommand command);
}
