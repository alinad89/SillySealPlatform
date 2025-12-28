package be.kdg.sillysealplatform.social.port.in.usecase;

import be.kdg.sillysealplatform.social.domain.FriendRequest;
import be.kdg.sillysealplatform.social.port.in.dto.command.FriendRequestCommand;

public interface SendFriendRequestUseCase {
    FriendRequest handle(FriendRequestCommand cmd);
}
