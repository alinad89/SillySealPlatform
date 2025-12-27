package be.kdg.sillysealplatform.social.port.in;

import be.kdg.sillysealplatform.social.port.in.command.FriendRequestDeclinedCommand;

public interface DeclineFriendRequestUseCase {
    void handle(FriendRequestDeclinedCommand cmd);
}
