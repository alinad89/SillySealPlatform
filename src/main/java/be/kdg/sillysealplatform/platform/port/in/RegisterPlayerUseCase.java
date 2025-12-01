package be.kdg.sillysealplatform.platform.port.in;

import be.kdg.sillysealplatform.platform.domain.Player;
import be.kdg.sillysealplatform.platform.port.in.command.RegisterPlayerCommand;

public interface RegisterPlayerUseCase {
    Player registerPlayer(RegisterPlayerCommand command);
}
