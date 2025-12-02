package be.kdg.sillysealplatform.social.core;

import be.kdg.sillysealplatform.social.domain.PlayerProjection;
import be.kdg.sillysealplatform.social.domain.ids.PlayerId;
import be.kdg.sillysealplatform.social.ports.in.query.ListFriendsQuery;
import be.kdg.sillysealplatform.social.ports.out.friendList.LoadFriendListPort;
import be.kdg.sillysealplatform.social.ports.out.playerProjection.LoadPlayerProjectionPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ListFriendsQueryImpl implements ListFriendsQuery {

    private final LoadFriendListPort loadFriendListPort;
    private final LoadPlayerProjectionPort loadPlayerProjectionPort;

    @Override
    public List<PlayerProjection> listFriendsForPlayer(UUID playerId) {
        var owner = PlayerId.of(playerId);

        var friendListOptional = loadFriendListPort.findByOwnerId(owner);

        if (friendListOptional.isEmpty()) {
            return Collections.emptyList();
        }

        var friendList = friendListOptional.get();

        return friendList.getFriends().stream()
                .map(loadPlayerProjectionPort::findById)
                .filter(java.util.Optional::isPresent)
                .map(java.util.Optional::get)
                .toList();
    }
}
