package be.kdg.sillysealplatform.developer.ports.in;

import be.kdg.sillysealplatform.developer.ports.in.command.MarkGameOnlineCommand;

public interface MarkGameOnlineUseCase {
    void markGameOnline(MarkGameOnlineCommand command);
}
