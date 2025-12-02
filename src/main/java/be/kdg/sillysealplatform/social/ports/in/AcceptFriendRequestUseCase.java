package be.kdg.sillysealplatform.social.ports.in;

import be.kdg.sillysealplatform.social.ports.in.command.AcceptFriendRequestCommand;

public interface AcceptFriendRequestUseCase {
    void handle(AcceptFriendRequestCommand command);
}
