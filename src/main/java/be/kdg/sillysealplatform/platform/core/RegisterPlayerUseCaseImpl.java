package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.domain.Player;
import be.kdg.sillysealplatform.platform.port.in.RegisterPlayerUseCase;
import be.kdg.sillysealplatform.platform.port.in.command.RegisterPlayerCommand;
import be.kdg.sillysealplatform.platform.port.out.SavePlayerPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class RegisterPlayerUseCaseImpl implements RegisterPlayerUseCase {
    private final SavePlayerPort savePlayerPort;

    @Override
    public Player registerPlayer(RegisterPlayerCommand command) {
        var createdPlayer = Player.create(command.username(),command.email(),command.sub());
        return savePlayerPort.save(createdPlayer);
    }
}
