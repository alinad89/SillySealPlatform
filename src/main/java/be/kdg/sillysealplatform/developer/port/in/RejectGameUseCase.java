package be.kdg.sillysealplatform.developer.port.in;

import be.kdg.sillysealplatform.developer.port.in.command.RejectGameCommand;

public interface RejectGameUseCase {
    void reject(RejectGameCommand command);
}
