package be.kdg.sillysealplatform.developer.domain.game;

import be.kdg.sillysealplatform.developer.domain.GameStatus;
import be.kdg.sillysealplatform.developer.domain.GameTags;
import be.kdg.sillysealplatform.developer.domain.value.Achievement;
import be.kdg.sillysealplatform.developer.domain.value.DeveloperApiKey;
import be.kdg.sillysealplatform.developer.domain.value.id.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.value.id.GameId;

import java.time.LocalDateTime;
import java.util.List;

public final class GameFactory {
    private GameFactory() {
    }

    public static Game register(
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
            DeveloperId developerId,
            GamePrice price,
            DeveloperApiKey developerApiKey
    ) {
        boolean isExternal = backendBundleUrl == null || backendBundleUrl.isEmpty();
        return new Game(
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
                developerId,
                isExternal,
                price,
                developerApiKey
        );
    }
    public static Game registerWithAchievements(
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
            DeveloperId developerId,
            List<Achievement> achievementsToAdd,
            GamePrice price
    ) {
        Game game = register(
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
                developerId,
                price,
                DeveloperApiKey.generateForExternalGame()
        );

        for (Achievement ach : achievementsToAdd) {
            game.addAchievement(
                    developerId,
                    ach.getName(),
                    ach.getInstructions(),
                    ach.getIconUrl()
            );
        }

        return game;
    }
    public static Game rehydrate(
            GameId id,
            DeveloperId developerId,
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
            LocalDateTime updatedAt,
            List<Achievement> achievements,
            GamePrice price,
            DeveloperApiKey developerApiKey
    ) {
        return new Game(
                id,
                name,
                description,
                rules,
                shortDescription,
                version,
                tags,
                url,
                thumbnailUrl,
                coverImageUrl,
                status,
                createdAt,
                updatedAt,
                backendBundleUrl,
                developerId,
                achievements,
                price,
                developerApiKey
        );
    }



}
