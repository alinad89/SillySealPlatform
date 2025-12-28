package be.kdg.sillysealplatform.developer.port.in.usecase;

import be.kdg.sillysealplatform.developer.port.in.dto.command.MarkGameReadyForPublishingCommand;

public interface MarkGameReadyForPublishingUseCase {
    void markGameReadyForPublishing(MarkGameReadyForPublishingCommand command);
}
