package be.kdg.sillysealplatform.developer.port.in.usecase;

import be.kdg.sillysealplatform.developer.port.in.dto.command.MarkGameOnlineCommand;

public interface MarkGameOnlineUseCase {
    void markGameOnline(MarkGameOnlineCommand command);
}
