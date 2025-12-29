package be.kdg.sillysealplatform.developer.adapter.out.jpa.entity;

import be.kdg.sillysealplatform.developer.adapter.out.jpa.entity.embeddable.AchievementJpaEntity;
import be.kdg.sillysealplatform.developer.domain.GameStatus;
import be.kdg.sillysealplatform.developer.domain.GameTags;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "games", schema = "developer")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class GameJpaEntity {

    @Id
    private UUID id;

    @Column(name = "developer_id", nullable = false)
    private UUID developerId;   // NEW

    @Column(name = "api_key", nullable = false)
    private UUID apiKey;

    @Column(name = "price_units", nullable = false)
    private BigDecimal price;

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "text")
    private String description;

    @Column(columnDefinition = "text")
    private String rules;

    @Column(name = "short_description")
    private String shortDescription;

    @Column(nullable = false)
    private String version;

    @ElementCollection
    @CollectionTable(schema = "developer", name = "game_tags", joinColumns = @JoinColumn(name = "game_id"))
    @Column(name = "tag")
    @Enumerated(EnumType.STRING)
    private List<GameTags> tags = new ArrayList<>();

    private String url;

    @OneToMany(
            mappedBy = "game",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<AchievementJpaEntity> achievements = new ArrayList<>();

    @Column(name = "thumbnail_url")
    private String thumbnailUrl;

    @Column(name = "cover_image_url")
    private String coverImageUrl;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private GameStatus status;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private String backendBundleUrl;


}
