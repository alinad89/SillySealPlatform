package be.kdg.sillysealplatform.social.adapters.out.entity.mappers;

import be.kdg.sillysealplatform.social.adapters.out.entity.FriendListJpaEntity;
import be.kdg.sillysealplatform.social.domain.FriendList;
import be.kdg.sillysealplatform.social.domain.ids.FriendListId;
import be.kdg.sillysealplatform.social.domain.ids.PlayerId;

import java.util.HashSet;
import java.util.stream.Collectors;

public class FriendListJpaMapper {

    private FriendListJpaMapper() {
    }

    public static FriendList fromJpa(FriendListJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        var friends = entity.getFriendIds().stream()
                .map(PlayerId::of)
                .collect(Collectors.toSet());

        return FriendList.rehydrate(
                new FriendListId(entity.getId()),
                PlayerId.of(entity.getOwnerId()),
                friends
        );
    }

    public static FriendListJpaEntity toJpa(FriendList friendList) {
        if (friendList == null) {
            return null;
        }

        var friendIds = friendList.getFriends().stream()
                .map(PlayerId::value)
                .collect(Collectors.toSet());

        return new FriendListJpaEntity(
                friendList.id().value(),
                friendList.owner().value(),
                friendIds
        );
    }
}
