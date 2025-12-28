package be.kdg.sillysealplatform.chatbot.core.projector;

import be.kdg.sillysealplatform.chatbot.domain.value.User;
import be.kdg.sillysealplatform.chatbot.port.in.projector.PlayerRegisteredProjector;
import be.kdg.sillysealplatform.chatbot.port.in.dto.command.ProjectPlayerRegisteredCommand;
import be.kdg.sillysealplatform.chatbot.port.out.user.SaveUserPort;
import org.springframework.stereotype.Service;

@Service
public class PlayerRegisteredProjectorImpl implements PlayerRegisteredProjector {
    private final SaveUserPort saveUserPort;

    public PlayerRegisteredProjectorImpl(SaveUserPort saveUserPort) {
        this.saveUserPort = saveUserPort;
    }

    @Override
    public void project(ProjectPlayerRegisteredCommand cmd) {
        saveUserPort.save(new User(cmd.id(), cmd.externalReference(), cmd.username()));
    }
}
