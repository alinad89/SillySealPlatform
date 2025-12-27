package be.kdg.sillysealplatform.developer.port.in;


import be.kdg.sillysealplatform.developer.port.in.command.TriggerSelfPlayCommand;

public interface TriggerSelfPlayUseCase {
    void trigger(TriggerSelfPlayCommand command);
}
