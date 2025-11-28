package be.kdg.sillysealplatform.social.adapters.out.entity.mappers;

import be.kdg.sillysealplatform.social.adapters.out.entity.LobbyInvitationJpaEntity;
import be.kdg.sillysealplatform.social.domain.LobbyInvitation;
import be.kdg.sillysealplatform.social.domain.ids.LobbyInvitationId;
import be.kdg.sillysealplatform.social.domain.ids.PlayerId;

public class LobbyInvitationJpaMapper {

    private LobbyInvitationJpaMapper() {
    }

    public static LobbyInvitation fromJpa(LobbyInvitationJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        return LobbyInvitation.rehydrate(
                new LobbyInvitationId(entity.getId()),
                PlayerId.of(entity.getSenderId()),
                PlayerId.of(entity.getReceiverId()),
                entity.getLobbyId(),
                entity.getIssuedAt(),
                entity.isAccepted()
        );
    }

    public static LobbyInvitationJpaEntity toJpa(LobbyInvitation invitation) {
        if (invitation == null) {
            return null;
        }

        return new LobbyInvitationJpaEntity(
                invitation.getId().value(),
                invitation.getSender().value(),
                invitation.getReceiver().value(),
                invitation.getLobbyId(),
                invitation.getIssuedAt(),
                invitation.isAccepted()
        );
    }
}
