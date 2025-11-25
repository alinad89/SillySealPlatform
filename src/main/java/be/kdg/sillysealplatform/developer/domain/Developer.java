package be.kdg.sillysealplatform.developer.domain;

import be.kdg.sillysealplatform.common.events.DomainEvent;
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
    private List<DomainEvent> events = new ArrayList<>();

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

    public Game createGame(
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

        if (this.id == null) {
            throw new IllegalStateException("Developer must have an id before registering games.");
        }

        Game game = Game.create(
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
        boolean found = false;
        for (Game g : games){
            if (g.getId().equals(game.getId())){
                found = true;
            }
        }

        if (!found){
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


        return game;
    }

    public Game markGameReadyForPublishing(Game game) {
        if (this.id == null) {
            throw new IllegalStateException("Developer must have an id before marking games ready for publishing.");
        }

        // TODO: add this back later -> ownership invariant in the domain
//        boolean found = false;
//        for (Game g : games) {
//            if (g.getId().equals(game.getId())) {
//                found = true;
//                break;
//            }
//        }
//
//        if (!found) {
//            throw new IllegalArgumentException(
//                    "Game " + game.getId() + " does not belong to developer " + this.id
//            );
//        }

        game.markReadyForPublishing();
        return game;
    }


}
