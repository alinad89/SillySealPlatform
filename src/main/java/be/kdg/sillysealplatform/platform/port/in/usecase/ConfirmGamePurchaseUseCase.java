package be.kdg.sillysealplatform.platform.port.in.usecase;

import be.kdg.sillysealplatform.platform.port.in.dto.command.ConfirmGamePurchaseCommand;

public interface ConfirmGamePurchaseUseCase {
    void handle(ConfirmGamePurchaseCommand command);
}
