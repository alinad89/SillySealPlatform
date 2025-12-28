package be.kdg.sillysealplatform.social.port.in.usecase;

import be.kdg.sillysealplatform.social.port.in.dto.command.RemoveFriendCommand;

public interface RemoveFriendUseCase {
    void handle(RemoveFriendCommand cmd);
}
