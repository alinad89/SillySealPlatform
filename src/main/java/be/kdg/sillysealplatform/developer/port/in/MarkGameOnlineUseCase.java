package be.kdg.sillysealplatform.developer.port.in;

import be.kdg.sillysealplatform.developer.port.in.command.MarkGameOnlineCommand;

public interface MarkGameOnlineUseCase {
    void markGameOnline(MarkGameOnlineCommand command);
}
