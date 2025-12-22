package be.kdg.sillysealplatform.social.ports.in;

import be.kdg.sillysealplatform.social.ports.in.command.FriendRequestDeclinedCommand;

public interface DeclineFriendRequestUseCase {
    void handle(FriendRequestDeclinedCommand cmd);
}
