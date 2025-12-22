package be.kdg.sillysealplatform.social.ports.in;

import be.kdg.sillysealplatform.social.ports.in.command.RemoveFriendCommand;

public interface RemoveFriendUseCase {
    void handle(RemoveFriendCommand cmd);
}
