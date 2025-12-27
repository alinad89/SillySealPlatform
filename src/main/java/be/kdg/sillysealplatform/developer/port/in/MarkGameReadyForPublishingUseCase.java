package be.kdg.sillysealplatform.developer.port.in;

import be.kdg.sillysealplatform.developer.port.in.command.MarkGameReadyForPublishingCommand;

public interface MarkGameReadyForPublishingUseCase {
    void markGameReadyForPublishing(MarkGameReadyForPublishingCommand command);
}
