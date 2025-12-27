package be.kdg.sillysealplatform.social.port.in;

import be.kdg.sillysealplatform.social.domain.PlayerProjection;
import be.kdg.sillysealplatform.social.port.in.command.ProjectPlayerProjectionCommand;

public interface PlayerProjectionProjector {
    PlayerProjection project(ProjectPlayerProjectionCommand command);
}
