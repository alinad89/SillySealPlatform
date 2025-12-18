package be.kdg.sillysealplatform.platform.adapter.out.entity;

import be.kdg.sillysealplatform.common.events.SelfPlayDifficulty;
import be.kdg.sillysealplatform.platform.domain.enums.AiType;
import be.kdg.sillysealplatform.platform.domain.enums.LobbyStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "lobbies")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class LobbyJpaEntity {

    @Id
    private UUID id;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "game_id", nullable = false)
    private GameProjectionJpaEntity game;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LobbyStatus status;

    @Enumerated(EnumType.STRING)
    @Column(name = "ai_type", nullable = false)
    private AiType aiType;

    @Enumerated(EnumType.STRING)
    @Column(name = "ai_difficulty")
    private SelfPlayDifficulty aiDifficulty;

    @Column(nullable = false, unique = true)
    private String key;
}
