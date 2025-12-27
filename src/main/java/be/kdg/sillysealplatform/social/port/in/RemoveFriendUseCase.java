package be.kdg.sillysealplatform.social.port.in;

import be.kdg.sillysealplatform.social.port.in.command.RemoveFriendCommand;

public interface RemoveFriendUseCase {
    void handle(RemoveFriendCommand cmd);
}
