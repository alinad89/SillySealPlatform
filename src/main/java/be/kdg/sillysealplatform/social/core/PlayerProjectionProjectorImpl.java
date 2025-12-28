package be.kdg.sillysealplatform.social.core;

import be.kdg.sillysealplatform.social.domain.PlayerProjection;
import be.kdg.sillysealplatform.social.domain.ExternalPlayerReference;
import be.kdg.sillysealplatform.social.domain.ids.PlayerId;
import be.kdg.sillysealplatform.social.port.in.projector.PlayerProjectionProjector;
import be.kdg.sillysealplatform.social.port.in.dto.command.ProjectPlayerProjectionCommand;
import be.kdg.sillysealplatform.social.port.out.playerProjection.SavePlayerProjectionPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PlayerProjectionProjectorImpl implements PlayerProjectionProjector {

    private final SavePlayerProjectionPort savePlayerProjectionPort;

    public PlayerProjectionProjectorImpl(SavePlayerProjectionPort savePlayerProjectionPort) {
        this.savePlayerProjectionPort = savePlayerProjectionPort;
    }

    @Override
    public PlayerProjection project(ProjectPlayerProjectionCommand command) {
        var playerProjection = new PlayerProjection(
                PlayerId.of(command.playerId()),
                ExternalPlayerReference.of(command.externalReference()),
                command.username(),
                command.email()
        );

        return savePlayerProjectionPort.save(playerProjection);
    }
}
