package be.kdg.sillysealplatform.developer.domain;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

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

    public static Developer create(String name, String email) {
        return new Developer(name, email);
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
                           List<String> tags,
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
}
