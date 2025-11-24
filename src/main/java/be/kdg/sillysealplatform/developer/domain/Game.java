package be.kdg.sillysealplatform.developer.domain;

import lombok.Getter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
public class Game {

    private GameId id;
    private String name;
    private String description;
    private String rules;
    private String shortDescription;
    private String version;
    private List<GameTags> tags;
    private String url; // if option 2 - we get it from them
                        // if option 1 - we build it ourselves

    // NEW
    private String thumbnailUrl;
    private String coverImageUrl;

    private GameStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String backendBundleUrl; // null when option 2

    private Game(
                 String name,
                 String description,
                 String shortDescription,
                 String rules,
                 String version,
                 List<GameTags> tags,
                 String url,
                 String thumbnailUrl,
                 String coverImageUrl,
                 String backendBundleUrl
    ) {

        this.name = name;
        this.description = description;
        this.shortDescription = shortDescription;
        this.rules = rules;
        this.version = version;
        this.tags = tags;
        this.url = url;
        this.thumbnailUrl = thumbnailUrl;
        this.coverImageUrl = coverImageUrl;
        this.backendBundleUrl = backendBundleUrl;
    }

    public static Game create(
                              String name,
                              String description,
                              String shortDescription,
                              String rules,
                              String version,
                              List<GameTags> tags,
                              String url,
                              String thumbnailUrl,
                              String coverImageUrl,
                              String backendBundleUrl
    ) {

        Game game = new Game(
                name,
                description,
                shortDescription,
                rules,
                version,
                tags,
                url,
                thumbnailUrl,
                coverImageUrl,
                backendBundleUrl
        );

        game.status = GameStatus.IN_DEVELOPMENT;
        game.createdAt = LocalDateTime.now();
        game.updatedAt = game.createdAt;
        return game;
    }

    public static Game rehydrate(GameId id,
                                 String name,
                                 String description,
                                 String shortDescription,
                                 String rules,
                                 String version,
                                 List<GameTags> tags,
                                 String url,
                                 String thumbnailUrl,
                                 String coverImageUrl,
                                 String backendBundleUrl,
                                 GameStatus status,
                                 LocalDateTime createdAt,
                                 LocalDateTime updatedAt) {

        Game game = new Game(
                name,
                description,
                shortDescription,
                rules,
                version,
                tags,
                url,
                thumbnailUrl,
                coverImageUrl,
                backendBundleUrl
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


    public void updateMetadata(
                               String description,
                               String rules,
                               String shortDescription,
                               List<GameTags> tags,
                               String version) {

        this.name = name;
        this.description = description;
        this.rules = rules;
        this.shortDescription = shortDescription;
        this.tags = tags;
        this.version = version;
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

}
