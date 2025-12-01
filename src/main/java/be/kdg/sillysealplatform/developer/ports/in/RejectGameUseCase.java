package be.kdg.sillysealplatform.developer.ports.in;

import be.kdg.sillysealplatform.developer.ports.in.command.RejectGameCommand;

public interface RejectGameUseCase {
    void reject(RejectGameCommand command);
}
