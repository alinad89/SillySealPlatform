package be.kdg.sillysealplatform.developer.ports.in;

import be.kdg.sillysealplatform.developer.ports.in.command.MarkGameReadyForPublishingCommand;

public interface MarkGameReadyForPublishingUseCase {
    void markGameReadyForPublishing(MarkGameReadyForPublishingCommand command);
}
