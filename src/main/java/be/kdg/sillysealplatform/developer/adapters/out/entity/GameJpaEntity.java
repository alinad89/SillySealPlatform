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
public class GameJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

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


    public GameJpaEntity(
            UUID id,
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
            LocalDateTime createdAt,
            LocalDateTime updatedAt,
            String backendBundleUrl
    ) {
        this.id = id;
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
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.backendBundleUrl = backendBundleUrl;
    }
}
