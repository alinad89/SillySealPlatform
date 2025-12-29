package be.kdg.sillysealplatform.platform.adapter.out.entity;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.UuidGenerator;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "owned_games", schema = "platform")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class OwnedGameJpaEntity {

    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "game_id", nullable = false)
    private GameProjectionJpaEntity game;

    @Column(nullable = false)
    private boolean favourite;

    @ElementCollection
    @CollectionTable(schema = "platform", name = "owned_game_achievements", joinColumns = @JoinColumn(name = "owned_game_id"))
    @Column(name = "achievement_id")
    private Set<UUID> achievementsObtained = new HashSet<>();

    @Column(name = "game_history_id", nullable = false)
    private UUID gameHistoryId;
}
