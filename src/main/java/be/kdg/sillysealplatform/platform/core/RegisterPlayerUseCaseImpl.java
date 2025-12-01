package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.domain.Player;
import be.kdg.sillysealplatform.platform.port.in.RegisterPlayerUseCase;
import be.kdg.sillysealplatform.platform.port.in.command.RegisterPlayerCommand;
import be.kdg.sillysealplatform.platform.port.out.SavePlayerPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class RegisterPlayerUseCaseImpl implements RegisterPlayerUseCase {
    private final List<SavePlayerPort> savePlayerPorts;

    @Override
    public Player registerPlayer(RegisterPlayerCommand command) {
        var createdPlayer = Player.create(command.username(), command.email(), command.sub());
        for (SavePlayerPort savePlayerPort : savePlayerPorts) {
            createdPlayer = savePlayerPort.save(createdPlayer);
        }
        return createdPlayer;
    }
}
