package be.kdg.sillysealplatform.platform.adapter.out.entity;

import be.kdg.sillysealplatform.platform.domain.enums.GameTags;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "game_projections", schema = "platform")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class GameProjectionJpaEntity {

    @Id
    private UUID id;

    @Column(nullable = false, unique = true)
    private String key;

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "text")
    private String description;

    @Column(columnDefinition = "text")
    private String rules;

    private String shortDescription;

    @Column(nullable = false)
    private String version;

    @Column(name = "price_units", nullable = false)
    private BigDecimal price;

    @ElementCollection
    @CollectionTable(schema = "platform", name = "game_projection_tags", joinColumns = @JoinColumn(name = "game_id"))
    @Column(name = "tag")
    @Enumerated(EnumType.STRING)
    private Set<GameTags> tags = new HashSet<>();

    private String url;

    @Column(name = "thumbnail_url")
    private String thumbnailUrl;

    @Column(name = "cover_image_url")
    private String coverImageUrl;

    @Column(nullable = false)
    private boolean external;

    @ElementCollection
    @CollectionTable(schema = "platform", name = "game_projection_achievements", joinColumns = @JoinColumn(name = "game_id"))
    private Set<ProjectionAchievementEmbeddable> achievements = new HashSet<>();

    @Embeddable
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ProjectionAchievementEmbeddable {
        @Column(name = "achievement_id", nullable = false, updatable = false)
        private UUID id;

        @Column(nullable = false)
        private String name;

        @Column(name = "icon_url")
        private String iconUrl;

        @Column(nullable = false)
        private String instructions;
    }
}
