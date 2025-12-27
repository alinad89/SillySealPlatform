package be.kdg.sillysealplatform.chatbot.port.in.projector;


import be.kdg.sillysealplatform.chatbot.port.in.dto.command.ProjectPlayerRegisteredCommand;

public interface PlayerRegisteredProjector {
    void project(ProjectPlayerRegisteredCommand cmd);
}
