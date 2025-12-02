package be.kdg.sillysealplatform.social.ports.in;

import be.kdg.sillysealplatform.social.domain.PlayerProjection;
import be.kdg.sillysealplatform.social.ports.in.command.ProjectPlayerProjectionCommand;

public interface PlayerProjectionProjector {
    PlayerProjection project(ProjectPlayerProjectionCommand command);
}
