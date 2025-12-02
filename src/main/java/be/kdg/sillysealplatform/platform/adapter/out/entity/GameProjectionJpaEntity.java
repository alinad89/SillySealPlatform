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

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "game_projections")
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

    @ElementCollection
    @CollectionTable(name = "game_projection_tags", joinColumns = @JoinColumn(name = "game_id"))
    @Column(name = "tag")
    @Enumerated(EnumType.STRING)
    private List<GameTags> tags = new ArrayList<>();

    private String url;

    @Column(name = "thumbnail_url")
    private String thumbnailUrl;

    @Column(name = "cover_image_url")
    private String coverImageUrl;

    @Column(name = "developer_name")
    private String developerName;

    @ElementCollection
    @CollectionTable(name = "game_projection_achievements", joinColumns = @JoinColumn(name = "game_id"))
    private List<ProjectionAchievementEmbeddable> achievements = new ArrayList<>();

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
