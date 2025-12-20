package be.kdg.sillysealplatform.platform.port.in;

import be.kdg.sillysealplatform.platform.port.in.command.ConfirmGamePurchaseCommand;

public interface ConfirmGamePurchaseUseCase {
    void handle(ConfirmGamePurchaseCommand command);
}
