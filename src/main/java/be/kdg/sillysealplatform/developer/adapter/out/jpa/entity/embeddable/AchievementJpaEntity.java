package be.kdg.sillysealplatform.developer.adapter.out.jpa.entity.embeddable;

import be.kdg.sillysealplatform.developer.adapter.out.jpa.entity.GameJpaEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "game_achievements", schema = "developer")
@Getter
@NoArgsConstructor
public class AchievementJpaEntity {

    @Id
    @Column(name = "achievement_id", nullable = false, updatable = false)
    private UUID achievementId;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "game_id", nullable = false)
    private GameJpaEntity game;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String instructions;

    @Column(name = "icon_url")
    private String iconUrl;

    public AchievementJpaEntity(
            UUID achievementId,
            GameJpaEntity game,
            String name,
            String instructions,
            String iconUrl
    ) {
        this.achievementId = achievementId;
        this.game = game;
        this.name = name;
        this.instructions = instructions;
        this.iconUrl = iconUrl;
    }


}
