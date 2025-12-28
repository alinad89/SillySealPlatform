package be.kdg.sillysealplatform.developer.domain.game;

import be.kdg.sillysealplatform.common.events.*;
import be.kdg.sillysealplatform.common.events.developer.*;
import be.kdg.sillysealplatform.common.events.platform.AchievementEventPayload;
import be.kdg.sillysealplatform.common.events.platform.GamePricePayload;
import be.kdg.sillysealplatform.common.events.platform.GamePublishedEvent;
import be.kdg.sillysealplatform.developer.domain.GameStatus;
import be.kdg.sillysealplatform.developer.domain.GameTags;
import be.kdg.sillysealplatform.developer.domain.exception.*;
import be.kdg.sillysealplatform.developer.domain.value.*;
import be.kdg.sillysealplatform.developer.domain.value.id.AchievementId;
import be.kdg.sillysealplatform.developer.domain.value.id.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.value.id.GameId;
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
    private List<GameTags> tags = new ArrayList<>();
    private String url;
    private DeveloperApiKey apiKey;

    private String thumbnailUrl;
    private String coverImageUrl;

    private GameStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String backendBundleUrl;

    private DeveloperId developerId;
    List<Achievement> achievements = new ArrayList<>();
    private GamePrice price;

    private final List<DomainEvent> events = new ArrayList<>();

    protected Game(
            String name,
            String description,
            String rules,
            String shortDescription,
            String version,
            List<GameTags> tags,
            String url,
            String thumbnailUrl,
            String coverImageUrl,
            String backendBundleUrl,
            DeveloperId developerId,
            boolean isExternal,
            GamePrice price,
            DeveloperApiKey developerApiKey
    ) {
        this(
                GameId.generate(),
                name,
                description,
                rules,
                shortDescription,
                version,
                tags,
                url,
                thumbnailUrl,
                coverImageUrl,
                isExternal ? GameStatus.ONLINE : GameStatus.IN_DEVELOPMENT,
                LocalDateTime.now(),
                LocalDateTime.now(),
                backendBundleUrl,
                developerId,
                new ArrayList<>(),
                price,
                developerApiKey
        );
        if (isExternal) {
            List<String> tagStrings = this.tags.stream()
                    .map(GameTags::name)
                    .toList();

            List<AchievementEventPayload> achievementPayloads = this.achievements.stream()
                    .map(a -> new AchievementEventPayload(
                            a.getId().id(),
                            a.getName(),
                            a.getInstructions(),
                            a.getIconUrl()
                    ))
                    .toList();

            registerEvent(new GamePublishedEvent(
                    this.id.id(),
                    this.name,
                    this.description,
                    this.thumbnailUrl,
                    this.coverImageUrl,
                    this.rules,
                    this.shortDescription,
                    tagStrings,
                    this.version,
                    achievementPayloads,
                    this.url,
                    isExternal,
                    new GamePricePayload(price.amount())
            ));
        }
    }



    protected Game(
            GameId id,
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
            String backendBundleUrl,
            DeveloperId developerId,
            List<Achievement> achievements,
            GamePrice price,
            DeveloperApiKey developerApiKey
    ) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.rules = rules;
        this.shortDescription = shortDescription;
        this.version = version;
        this.tags = tags != null ? new ArrayList<>(tags) : new ArrayList<>();
        this.url = url;
        this.thumbnailUrl = thumbnailUrl;
        this.coverImageUrl = coverImageUrl;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.backendBundleUrl = backendBundleUrl;
        this.developerId = developerId;
        this.achievements = achievements != null ? new ArrayList<>(achievements) : new ArrayList<>();
        this.price = price;
        this.apiKey = developerApiKey;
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

        // Publish GamePublishedEvent for Platform BC to create game projection
        List<String> tagStrings = this.tags.stream()
                .map(GameTags::name)
                .toList();

        List<AchievementEventPayload> achievementPayloads = this.achievements.stream()
                .map(a -> new AchievementEventPayload(
                        a.getId().id(),
                        a.getName(),
                        a.getInstructions(),
                        a.getIconUrl()
                ))
                .toList();

        registerEvent(new GamePublishedEvent(
                this.id.id(),
                this.name,
                this.description,
                this.thumbnailUrl,
                this.coverImageUrl,
                this.rules,
                this.shortDescription,
                tagStrings,
                this.version,
                achievementPayloads,
                this.url,
                false, // Not external
                new GamePricePayload(price.amount())
        ));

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


    public void requestSelfPlay(int episodes, SelfPlayDifficulty playerOneDifficulty,
                                SelfPlayDifficulty playerTwoDifficulty, MctsConfig mctsConfig) {
        if (this.status != GameStatus.ONLINE) {
            throw new IllegalStateException(
                    "Self-play can only be requested when the game is ONLINE. Current status: " + this.status
            );
        }

        registerEvent(new GameSelfPlayRequestedEvent(
                this.id.id(),
                episodes,
                playerOneDifficulty,
                playerTwoDifficulty,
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
        if (achievements.stream().anyMatch(a -> a.getName().equals(name))) {
            throw new AchievementAlreadyExistException("Achievement with this name already exists.");
        }
//        if (this.status != GameStatus.IN_DEVELOPMENT) {
//            throw new AchievementModificationNotAllowedException(this.id, this.status);
//        }

        Achievement achievement = Achievement.create(name, instructions, iconUrl);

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

        if (this.achievements == null || this.achievements.isEmpty()) {
            throw new AchievementNotFoundException(achievementId);
        }

        var target = this.achievements.stream()
                .filter(a -> a.getId().equals(achievementId))
                .findFirst()
                .orElseThrow(() -> new AchievementNotFoundException(achievementId));

        this.achievements.remove(target);

        touch();
    }


    public void updateAchievement(
            DeveloperId developerId,
            AchievementId achievementId,
            String name,
            String instructions,
            String iconUrl
    ) {
        ensureOwnedBy(developerId);

//        if (this.status != GameStatus.IN_DEVELOPMENT) {
//            throw new AchievementModificationNotAllowedException(this.id, this.status);
//        }

        Achievement target = this.achievements.stream()
                .filter(a -> a.getId().equals(achievementId))
                .findFirst()
                .orElseThrow(() -> new AchievementNotFoundException(achievementId));

        target.update(name, instructions, iconUrl);

        touch();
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
