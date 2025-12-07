package be.kdg.sillysealplatform.platform.adapter.out.entity.mappers;

import be.kdg.sillysealplatform.platform.adapter.out.entity.LobbyMembershipJpaEntity;
import be.kdg.sillysealplatform.platform.adapter.out.entity.PlayerJpaEntity;
import be.kdg.sillysealplatform.platform.domain.lobby.LobbyMembership;
import be.kdg.sillysealplatform.platform.domain.value.LobbyMembershipId;
import be.kdg.sillysealplatform.platform.domain.Player;

import java.util.ArrayList;
import java.util.List;

public final class LobbyMembershipJpaMapper {

    private LobbyMembershipJpaMapper() {
    }

    public static LobbyMembership fromJpa(LobbyMembershipJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        var participants = entity.getOtherParticipants() != null
                ? entity.getOtherParticipants().stream()
                    .map(PlayerJpaMapper::fromJpa)
                    .toList()
                : new ArrayList<Player>();

        return LobbyMembership.rehydrate(
                new LobbyMembershipId(entity.getId()),
                PlayerJpaMapper.fromJpa(entity.getMember()),
                new ArrayList<>(participants),
                LobbyJpaMapper.fromJpa(entity.getLobby()),
                entity.getLink(),
                entity.isOwner()
        );
    }

    public static LobbyMembershipJpaEntity toJpa(LobbyMembership membership) {
        if (membership == null) {
            return null;
        }

        List<PlayerJpaEntity> participants = membership.getOtherParticipants() != null
                ? membership.getOtherParticipants().stream()
                    .map(PlayerJpaMapper::toJpa)
                    .toList()
                : new ArrayList<>();

        return new LobbyMembershipJpaEntity(
                membership.getId() != null ? membership.getId().id() : null,
                PlayerJpaMapper.toJpa(membership.getMember()),
                LobbyJpaMapper.toJpa(membership.getLobby()),
                participants,
                membership.getLink() != null ? membership.getLink() : "",
                membership.isOwner()
        );
    }
}
