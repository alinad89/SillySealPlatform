package be.kdg.sillysealplatform.developer.domain.ports.in;

import be.kdg.sillysealplatform.developer.domain.ports.in.command.MarkGameOnlineCommand;

public interface MarkGameOnlineUseCase {
    void markGameOnline(MarkGameOnlineCommand command);
}
