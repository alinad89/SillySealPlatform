package be.kdg.sillysealplatform.social.adapters.out.entity.mappers;

import be.kdg.sillysealplatform.social.adapters.out.entity.FriendRequestJpaEntity;
import be.kdg.sillysealplatform.social.domain.FriendRequest;
import be.kdg.sillysealplatform.social.domain.ids.FriendRequestId;
import be.kdg.sillysealplatform.social.domain.ids.PlayerId;

public class FriendRequestJpaMapper {

    private FriendRequestJpaMapper() {
    }

    public static FriendRequest fromJpa(FriendRequestJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        return FriendRequest.rehydrate(
                new FriendRequestId(entity.getId()),
                PlayerId.of(entity.getSenderId()),
                PlayerId.of(entity.getReceiverId()),
                entity.getIssuedAt(),
                entity.isAccepted()
        );
    }

    public static FriendRequestJpaEntity toJpa(FriendRequest friendRequest) {
        if (friendRequest == null) {
            return null;
        }

        return new FriendRequestJpaEntity(
                friendRequest.id().value(),
                friendRequest.sender().value(),
                friendRequest.receiver().value(),
                friendRequest.issuedAt(),
                friendRequest.isAccepted()
        );
    }
}
