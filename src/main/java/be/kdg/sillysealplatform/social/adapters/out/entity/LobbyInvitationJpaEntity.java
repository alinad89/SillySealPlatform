package be.kdg.sillysealplatform.social.adapters.out.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "lobby_invitations", schema = "social")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class LobbyInvitationJpaEntity {

    @Id
    private UUID id;

    @Column(nullable = false)
    private UUID senderId;

    @Column(nullable = false)
    private UUID receiverId;

    @Column(nullable = false)
    private UUID lobbyId;

    @Column(nullable = false)
    private Instant issuedAt;

    @Column(nullable = false)
    private boolean accepted;
}
