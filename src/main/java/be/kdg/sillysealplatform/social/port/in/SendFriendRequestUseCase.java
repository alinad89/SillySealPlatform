package be.kdg.sillysealplatform.social.port.in;

import be.kdg.sillysealplatform.social.domain.FriendRequest;
import be.kdg.sillysealplatform.social.port.in.command.FriendRequestCommand;

public interface SendFriendRequestUseCase {
    FriendRequest handle(FriendRequestCommand cmd);
}
