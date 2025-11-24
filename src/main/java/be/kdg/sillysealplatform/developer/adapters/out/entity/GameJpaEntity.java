package be.kdg.sillysealplatform.developer.adapters.out.entity;

import be.kdg.sillysealplatform.developer.domain.GameStatus;
import be.kdg.sillysealplatform.developer.domain.GameTags;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "games")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class GameJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "developer_id", nullable = false)
    private DeveloperJpaEntity developer;

    @Column(nullable = false)
    private String key;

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
    @CollectionTable(name = "game_tags", joinColumns = @JoinColumn(name = "game_id"))
    @Column(name = "tag")
    @Enumerated(EnumType.STRING)
    private List<GameTags> tags = new ArrayList<>();

    private String url;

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
    private String frontendBundleUrl;


    public GameJpaEntity(
            UUID id,
            String key,
            String name,
            String description,
            String rules,
            String shortDescription,
            String version,
            List<GameTags> tags,
            String url,
            String thumbnailUrl,
            String coverImageUrl,
            GameStatus status,
            DeveloperJpaEntity developer,
            LocalDateTime createdAt,
            LocalDateTime updatedAt,
            String backendBundleUrl,
            String frontendBundleUrl
    ) {
        this.id = id;
        this.key = key;
        this.name = name;
        this.description = description;
        this.rules = rules;
        this.shortDescription = shortDescription;
        this.version = version;
        this.tags = tags;
        this.url = url;
        this.thumbnailUrl = thumbnailUrl;
        this.coverImageUrl = coverImageUrl;
        this.status = status;
        this.developer = developer;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.backendBundleUrl = backendBundleUrl;
        this.frontendBundleUrl = frontendBundleUrl;
    }
}
