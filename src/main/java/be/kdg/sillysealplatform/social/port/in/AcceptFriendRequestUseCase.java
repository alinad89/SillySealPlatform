package be.kdg.sillysealplatform.social.port.in;

import be.kdg.sillysealplatform.social.port.in.command.AcceptFriendRequestCommand;

public interface AcceptFriendRequestUseCase {
    void handle(AcceptFriendRequestCommand command);
}
