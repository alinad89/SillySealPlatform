package be.kdg.sillysealplatform.platform.adapter.out.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "lobby_memberships", schema = "platform")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class LobbyMembershipJpaEntity {

    @Id
    private UUID id;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "member_id", nullable = false)
    private PlayerJpaEntity member;

    @ManyToOne(fetch = FetchType.EAGER, optional = true, cascade = CascadeType.ALL)
    @JoinColumn(name = "lobby_id")
    private LobbyJpaEntity lobby;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            schema = "platform",
            name = "lobby_membership_participants",
            joinColumns = @JoinColumn(name = "membership_id"),
            inverseJoinColumns = @JoinColumn(name = "participant_id")
    )
    private List<PlayerJpaEntity> otherParticipants = new ArrayList<>();

    @Column(nullable = false)
    private String link;

    @Column(nullable = false)
    private boolean isOwner;
}
