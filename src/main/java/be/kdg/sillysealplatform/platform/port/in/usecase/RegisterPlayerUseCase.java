package be.kdg.sillysealplatform.platform.port.in.usecase;

import be.kdg.sillysealplatform.platform.domain.Player;
import be.kdg.sillysealplatform.platform.port.in.dto.command.RegisterPlayerCommand;

public interface RegisterPlayerUseCase {
    Player registerPlayer(RegisterPlayerCommand command);
}
