package be.kdg.sillysealplatform.developer.domain;

import lombok.Getter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
public class Game {

    private GameId id;
    private String key;
    private String name;
    private String description;
    private String rules;
    private String shortDescription;
    private String version;
    private List<String> tags;
    private String url;

    // NEW
    private String thumbnailUrl;
    private String coverImageUrl;

    private GameStatus status;
    private DeveloperId developer;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String backendBundleUrl;
    private String frontendBundleUrl;

    private Game(DeveloperId developer,
                 String key,
                 String name,
                 String description,
                 String shortDescription,
                 String rules,
                 String version,
                 List<String> tags,
                 String url,
                 String thumbnailUrl,
                 String coverImageUrl,
                 String backendBundleUrl,
                 String frontendBundleUrl) {

        this.developer = developer;
        this.key = key;
        this.name = name;
        this.description = description;
        this.shortDescription = shortDescription;
        this.rules = rules;
        this.version = version;
        this.tags = tags != null ? new ArrayList<>(tags) : new ArrayList<>();
        this.url = url;
        this.thumbnailUrl = thumbnailUrl;
        this.coverImageUrl = coverImageUrl;
        this.backendBundleUrl = backendBundleUrl;
        this.frontendBundleUrl = frontendBundleUrl;
    }

    public static Game create(DeveloperId developer,
                              String key,
                              String name,
                              String description,
                              String shortDescription,
                              String rules,
                              String version,
                              List<String> tags,
                              String url,
                              String thumbnailUrl,
                              String coverImageUrl,
                              String backendBundleUrl,
                              String frontendBundleUrl) {

        Game game = new Game(
                developer,
                key,
                name,
                description,
                shortDescription,
                rules,
                version,
                tags,
                url,
                thumbnailUrl,
                coverImageUrl,
                backendBundleUrl,
                frontendBundleUrl
        );

        game.status = GameStatus.IN_DEVELOPMENT;
        game.createdAt = LocalDateTime.now();
        game.updatedAt = game.createdAt;
        return game;
    }

    public static Game rehydrate(GameId id,
                                 DeveloperId developer,
                                 String key,
                                 String name,
                                 String description,
                                 String shortDescription,
                                 String rules,
                                 String version,
                                 List<String> tags,
                                 String url,
                                 String thumbnailUrl,
                                 String coverImageUrl,
                                 String backendBundleUrl,
                                 String frontendBundleUrl,
                                 GameStatus status,
                                 LocalDateTime createdAt,
                                 LocalDateTime updatedAt) {

        Game game = new Game(
                developer,
                key,
                name,
                description,
                shortDescription,
                rules,
                version,
                tags,
                url,
                thumbnailUrl,
                coverImageUrl,
                backendBundleUrl,
                frontendBundleUrl
        );

        game.id = id;
        game.status = status;
        game.createdAt = createdAt;
        game.updatedAt = updatedAt;
        return game;
    }

    private void updatedAt() {
        this.updatedAt = LocalDateTime.now();
    }


    public void markReadyForPublishing() {
        if (this.status != GameStatus.IN_DEVELOPMENT) {
            throw new IllegalStateException(
                    "Game can only be marked READY_FOR_PUBLISHING from IN_DEVELOPMENT."
            );
        }
        this.status = GameStatus.READY_FOR_PUBLISHING;
        updatedAt();
    }

    public void markOnline() {
        if (this.status != GameStatus.READY_FOR_PUBLISHING) {
            throw new IllegalStateException(
                    "Game can only be marked ONLINE from READY_FOR_PUBLISHING."
            );
        }
        this.status = GameStatus.ONLINE;
        updatedAt();
    }

    public void reject() {
        if (this.status != GameStatus.READY_FOR_PUBLISHING) {
            throw new IllegalStateException(
                    "Game can only be rejected from READY_FOR_PUBLISHING."
            );
        }
        this.status = GameStatus.REJECTED;
        updatedAt();
    }



    public void updateMetadata(String name,
                               String description,
                               String rules,
                               String shortDescription,
                               List<String> tags,
                               String version,
                               String url) {

        this.name = name;
        this.description = description;
        this.rules = rules;
        this.shortDescription = shortDescription;
        this.tags = tags != null ? new ArrayList<>(tags) : new ArrayList<>();
        this.version = version;
        this.url = url;
        this.updatedAt = LocalDateTime.now();
    }

    public void updateImages(String thumbnailUrl, String coverImageUrl) {
        this.thumbnailUrl = thumbnailUrl;
        this.coverImageUrl = coverImageUrl;
        this.updatedAt = LocalDateTime.now();
    }

    public void updateBackendBundle(String newBackendBundleUrl) {
        this.backendBundleUrl = newBackendBundleUrl;
        this.updatedAt = LocalDateTime.now();
    }

    public void updateFrontendBundle(String newFrontendBundleUrl) {
        this.frontendBundleUrl = newFrontendBundleUrl;
        this.updatedAt = LocalDateTime.now();
    }
}
