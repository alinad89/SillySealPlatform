package be.kdg.sillysealplatform.developer.ports.in;


import be.kdg.sillysealplatform.developer.ports.in.command.TriggerSelfPlayCommand;

public interface TriggerSelfPlayUseCase {
    void trigger(TriggerSelfPlayCommand command);
}
