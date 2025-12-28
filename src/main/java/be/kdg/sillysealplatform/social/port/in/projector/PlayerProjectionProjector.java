package be.kdg.sillysealplatform.social.port.in.projector;

import be.kdg.sillysealplatform.social.domain.PlayerProjection;
import be.kdg.sillysealplatform.social.port.in.dto.command.ProjectPlayerProjectionCommand;

public interface PlayerProjectionProjector {
    PlayerProjection project(ProjectPlayerProjectionCommand command);
}
