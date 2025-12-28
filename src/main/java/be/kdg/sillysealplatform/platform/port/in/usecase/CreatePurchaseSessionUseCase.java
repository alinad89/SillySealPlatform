package be.kdg.sillysealplatform.platform.port.in.usecase;

import be.kdg.sillysealplatform.platform.port.in.dto.command.CreatePurchaseSessionCommand;

public interface CreatePurchaseSessionUseCase {
    String handle(CreatePurchaseSessionCommand command);
}
