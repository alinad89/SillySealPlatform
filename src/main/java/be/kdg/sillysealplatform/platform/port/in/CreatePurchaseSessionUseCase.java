package be.kdg.sillysealplatform.platform.port.in;

import be.kdg.sillysealplatform.platform.port.in.command.CreatePurchaseSessionCommand;

public interface CreatePurchaseSessionUseCase {
    String handle(CreatePurchaseSessionCommand command);
}
