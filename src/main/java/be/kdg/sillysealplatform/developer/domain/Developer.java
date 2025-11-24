package be.kdg.sillysealplatform.developer.domain;

import lombok.Getter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
public class Developer {

    private DeveloperId id;
    private String name;
    private String email;
    private List<Game> games;

    private Developer(String name, String email) {
        this.name = name;
        this.email = email;
        this.games = new ArrayList<>();
    }

    public static Developer create(DeveloperId id, String name, String email) {
        Developer developer = new Developer(name, email);
        developer.id = (id != null)
                ? id
                : new DeveloperId(UUID.randomUUID());
        return developer;
    }

    public static Developer rehydrate(DeveloperId id, String name, String email, List<Game> games) {
        Developer developer = new Developer(name, email);
        developer.id = id;
        developer.games = games != null ? games : new ArrayList<>();
        return developer;
    }

    public Game createGame(String key,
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
                           String frontendBundleUrl) {

        if (this.id == null) {
            throw new IllegalStateException("Developer must have an id before registering games.");
        }

        Game game = Game.create(
                this.id,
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

        this.games.add(game);
        return game;
    }

    public Game editGame(Game game,
                         String description,
                         String rules,
                         String shortDescription,
                         List<GameTags> tags,
                         String version,
                         String thumbnailUrl,
                         String coverImageUrl,
                         String backendBundleUrl,
                         String frontendBundleUrl) {

        if (this.id == null) {
            throw new IllegalStateException("Developer must have an id before editing games.");
        }

        // Ownership invariant in the domain
        if (!game.getDeveloper().equals(this.id)) {
            throw new IllegalArgumentException(
                    "Game " + game.getId() + " does not belong to developer " + this.id
            );
        }

        boolean hasMetadataChanges =
                description != null ||
                        rules != null ||
                        shortDescription != null ||
                        tags != null ||
                        version != null;

        if (hasMetadataChanges) {
            game.updateMetadata(
                    description != null ? description : game.getDescription(),
                    rules != null ? rules : game.getRules(),
                    shortDescription != null ? shortDescription : game.getShortDescription(),
                    tags != null ? tags : game.getTags(),
                    version != null ? version : game.getVersion()

            );
        }

        // --- images ---
        if (thumbnailUrl != null || coverImageUrl != null) {
            String newThumbnail = thumbnailUrl != null ? thumbnailUrl : game.getThumbnailUrl();
            String newCover = coverImageUrl != null ? coverImageUrl : game.getCoverImageUrl();
            game.updateImages(newThumbnail, newCover);
        }

        // --- bundles ---
        if (backendBundleUrl != null) {
            game.updateBackendBundle(backendBundleUrl);
        }
        if (frontendBundleUrl != null) {
            game.updateFrontendBundle(frontendBundleUrl);
        }

        return game;
    }


}
