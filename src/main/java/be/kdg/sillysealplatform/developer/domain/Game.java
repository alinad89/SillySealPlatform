package be.kdg.sillysealplatform.developer.domain;

import be.kdg.sillysealplatform.common.events.*;

import be.kdg.sillysealplatform.developer.domain.exception.AchievementModificationNotAllowedException;
import be.kdg.sillysealplatform.developer.domain.exception.AchievementRemovalNotAllowedException;
import be.kdg.sillysealplatform.developer.domain.exception.GameAccessNotAllowedException;
import be.kdg.sillysealplatform.developer.domain.exception.GameRemovalNotAllowedException;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
public class Game {

    private GameId id;
    private String name;
    private String description;
    private String rules;
    private String shortDescription;
    private String version;
    private List<GameTags> tags;
    private String url;

    private String thumbnailUrl;
    private String coverImageUrl;

    private GameStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String backendBundleUrl;

    private DeveloperId developerId;
    List<Achievement> achievements;

    private final List<DomainEvent> events = new ArrayList<>();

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
            String backendBundleUrl,
            DeveloperId developerId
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
        this.developerId = developerId;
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
            String backendBundleUrl,
            DeveloperId developerId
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
                backendBundleUrl,
                developerId
        );
        game.id = new GameId(UUID.randomUUID());
        game.status = GameStatus.IN_DEVELOPMENT;
        game.createdAt = LocalDateTime.now();
        game.updatedAt = game.createdAt;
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
            List<Achievement> achievements
    ) {
        Game game = new Game(
                name,
                description,
                shortDescription,
                rules,
                version,
                tags != null ? tags : new ArrayList<>(),
                url,
                thumbnailUrl,
                coverImageUrl,
                backendBundleUrl,
                developerId
        );

        game.id = id;
        game.status = status;
        game.createdAt = createdAt;
        game.updatedAt = updatedAt;
        game.achievements = achievements != null ? achievements : new ArrayList<>();

        return game;
    }


    private void touch() {
        this.updatedAt = LocalDateTime.now();
    }

    public void markReadyForPublishing(DeveloperId developerId) {
        ensureOwnedBy(developerId);
        if (this.status != GameStatus.IN_DEVELOPMENT) {
            throw new IllegalStateException(
                    "Game can only be marked READY_FOR_PUBLISHING from IN_DEVELOPMENT."
            );
        }
        this.status = GameStatus.READY_FOR_PUBLISHING;
        touch();
    }

    public void markOnline() {
        if (this.status != GameStatus.READY_FOR_PUBLISHING) {
            throw new IllegalStateException(
                    "Game can only be marked ONLINE from READY_FOR_PUBLISHING."
            );
        }
        this.status = GameStatus.ONLINE;
        touch();

        if (this.backendBundleUrl != null && !this.backendBundleUrl.isBlank()) {
            registerEvent(new GameMarkedOnlineWithBackendBundle(
                    this.id.id(),
                    this.name,
                    this.backendBundleUrl
            ));
            registerEvent(new GameBackendBundleUploadedEvent(
                    this.id.id(),
                    this.backendBundleUrl
            ));
        } else {
            registerEvent(new GameMarkedOnlineWithoutBackendBundle(
                    this.id.id(),
                    this.name
            ));
        }
    }

    public void reject() {
        if (this.status != GameStatus.READY_FOR_PUBLISHING) {
            throw new IllegalStateException(
                    "Game can only be rejected from READY_FOR_PUBLISHING."
            );
        }
        this.status = GameStatus.REJECTED;
        touch();
    }

    public void updateMetadata(
            String description,
            String rules,
            String shortDescription,
            List<GameTags> tags,
            String version
    ) {
        this.description = description;
        this.rules = rules;
        this.shortDescription = shortDescription;
        this.tags = tags;
        this.version = version;
        touch();
    }

    public void updateImages(String thumbnailUrl, String coverImageUrl) {
        this.thumbnailUrl = thumbnailUrl;
        this.coverImageUrl = coverImageUrl;
        touch();
    }

    public void updateBackendBundle(String newBackendBundleUrl) {
        this.backendBundleUrl = newBackendBundleUrl;
        touch();
    }


    public void remove(DeveloperId requestedBy) {
        // wrong developer
        if (!this.developerId.equals(requestedBy)) {
            throw GameRemovalNotAllowedException.wrongDeveloper(
                    this.id,
                    requestedBy,
                    this.developerId
            );
        }

        if (this.status == GameStatus.ONLINE) {
            throw GameRemovalNotAllowedException.invalidStatus(this.id, this.status);
        }

        var devId = this.developerId.id();
        registerEvent(new GameRemovedEvent(
                this.id.id(),
                this.name,
                devId
        ));
    }
    public void ensureOwnedBy(DeveloperId developerId) {
        if (!this.developerId.equals(developerId)) {
            throw new GameAccessNotAllowedException(this.id, developerId);
        }
    }


    public void requestSelfPlay(int episodes, MctsConfig mctsConfig) {
        if (this.status != GameStatus.ONLINE) {
            throw new IllegalStateException(
                    "Self-play can only be requested when the game is ONLINE. Current status: " + this.status
            );
        }

        registerEvent(new GameSelfPlayRequestedEvent(
                this.id.id(),
                episodes,
                mctsConfig
        ));
    }

    public Achievement addAchievement(
            DeveloperId developerId,
            String name,
            String instructions,
            String iconUrl
    ) {
        ensureOwnedBy(developerId);

        if (this.status != GameStatus.IN_DEVELOPMENT) {
            throw new AchievementModificationNotAllowedException(this.id, this.status);
        }

        Achievement achievement = Achievement.create(name, instructions, iconUrl);

        if (this.achievements == null) {
            this.achievements = new ArrayList<>();
        }
        this.achievements.add(achievement);


        touch();
        return achievement;
    }

    public void removeAchievement(
            DeveloperId developerId,
            AchievementId achievementId
    ) {
        ensureOwnedBy(developerId);

        if (this.status != GameStatus.IN_DEVELOPMENT) {
            throw new AchievementRemovalNotAllowedException(this.id, this.status);
        }

        if (this.achievements == null || achievements.isEmpty()) {
            throw new IllegalArgumentException("This game has no achievements to remove.");
        }

        boolean removed = this.achievements.removeIf(a -> a.id().equals(achievementId));

        if (!removed) {
            throw new IllegalArgumentException("Achievement with id %s not found."
                    .formatted(achievementId.id()));
        }

        touch();
    }



    public Achievement updateAchievement(
            DeveloperId developerId,
            AchievementId achievementId,
            String name,
            String instructions,
            String iconUrl
    ) {
        ensureOwnedBy(developerId);

        if (this.status != GameStatus.IN_DEVELOPMENT) {
            throw new AchievementModificationNotAllowedException(this.id, this.status);
        }

        if (this.achievements == null || achievements.isEmpty()) {
            throw new IllegalArgumentException("No achievements exist for this game.");
        }

        Achievement old = this.achievements.stream()
                .filter(a -> a.id().equals(achievementId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Achievement with ID %s not found".formatted(achievementId.id())
                ));

        this.achievements.remove(old);

        Achievement updated = new Achievement(
                achievementId,
                name,
                instructions,
                iconUrl
        );

        // 4. Add updated version
        this.achievements.add(updated);

        touch();
        return updated;
    }



    // events

    private void registerEvent(DomainEvent event) {
        events.add(event);
    }

    public List<DomainEvent> pullEvents() {
        List<DomainEvent> copy = List.copyOf(events);
        events.clear();
        return copy;
    }
}
