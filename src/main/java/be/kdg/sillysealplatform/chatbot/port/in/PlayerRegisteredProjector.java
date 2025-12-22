package be.kdg.sillysealplatform.chatbot.port.in;


import be.kdg.sillysealplatform.chatbot.port.in.command.ProjectPlayerRegisteredCommand;

public interface PlayerRegisteredProjector {
    void project(ProjectPlayerRegisteredCommand cmd);
}
