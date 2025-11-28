package be.kdg.sillysealplatform.social.ports.in;

import be.kdg.sillysealplatform.social.domain.FriendRequest;
import be.kdg.sillysealplatform.social.ports.in.command.FriendRequestCommand;

public interface SendFriendRequestUseCase {
    FriendRequest handle(FriendRequestCommand cmd);
}
