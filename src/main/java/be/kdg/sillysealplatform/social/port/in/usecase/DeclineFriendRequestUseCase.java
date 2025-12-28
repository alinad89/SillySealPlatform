package be.kdg.sillysealplatform.social.port.in.usecase;

import be.kdg.sillysealplatform.social.port.in.dto.command.FriendRequestDeclinedCommand;

public interface DeclineFriendRequestUseCase {
    void handle(FriendRequestDeclinedCommand cmd);
}
