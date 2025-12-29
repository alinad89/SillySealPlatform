package be.kdg.sillysealplatform.developer.port.in.usecase;

import be.kdg.sillysealplatform.developer.port.in.dto.command.RejectGameCommand;

public interface RejectGameUseCase {
    void reject(RejectGameCommand command);
}
