package be.kdg.sillysealplatform.social.port.in.usecase;

import be.kdg.sillysealplatform.social.port.in.dto.command.AcceptFriendRequestCommand;

public interface AcceptFriendRequestUseCase {
    void handle(AcceptFriendRequestCommand command);
}
