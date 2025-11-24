package be.kdg.sillysealplatform.developer.domain.ports.in;

import be.kdg.sillysealplatform.developer.domain.ports.in.command.MarkGameReadyForPublishingCommand;

public interface MarkGameReadyForPublishingUseCase {
    void markGameReadyForPublishing(MarkGameReadyForPublishingCommand command);
}
