package be.kdg.sillysealplatform.developer.domain.ports.in;

import be.kdg.sillysealplatform.developer.domain.ports.in.command.TriggerSelfPlayCommand;

public interface TriggerSelfPlayUseCase {
    void trigger(TriggerSelfPlayCommand command);
}
