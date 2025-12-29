package be.kdg.sillysealplatform.developer.port.in.usecase;


import be.kdg.sillysealplatform.developer.port.in.dto.command.TriggerSelfPlayCommand;

public interface TriggerSelfPlayUseCase {
    void trigger(TriggerSelfPlayCommand command);
}
