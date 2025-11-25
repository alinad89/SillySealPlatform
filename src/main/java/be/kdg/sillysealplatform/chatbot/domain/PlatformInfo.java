package be.kdg.sillysealplatform.chatbot.domain;

import be.kdg.sillysealplatform.common.events.DomainEvent;
import be.kdg.sillysealplatform.common.events.chatbot.PlatformInfoUpdatedEvent;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class PlatformInfo {
    private String gameplayInfo;
    private String navigationInfo;
    private String accountManagementInfo;
    private List<DomainEvent> events = new ArrayList<>();

    private static final String GAMEPLAY_INFO_DEFAULT = "Gameplay info";
    private static final String NAVIGATION_INFO_DEFAULT = "Navigation info";
    private static final String ACCOUNT_MANAGEMENT_INFO_DEFAULT = "Account management info";

    private static PlatformInfo instance;

    private PlatformInfo(String gameplayInfo,
                         String navigationInfo,
                         String accountManagementInfo) {
        this.setGameplayInfo(gameplayInfo);
        this.setNavigationInfo(navigationInfo);
        this.setAccountManagementInfo(accountManagementInfo);
    }

    public static PlatformInfo init(String gameplayInfo,
                                                 String navigationInfo,
                                                 String accountManagementInfo) {
        if (instance != null) {
            throw new IllegalStateException("PlatformInfo already initialized");
        }
        instance = new PlatformInfo(gameplayInfo, navigationInfo, accountManagementInfo);
        instance.addEventPlatformInfoUpdated();
        return instance;
    }

    public static boolean isInitialized() {
        return instance != null;
    }

    public static PlatformInfo init() {
        return init(GAMEPLAY_INFO_DEFAULT, NAVIGATION_INFO_DEFAULT, ACCOUNT_MANAGEMENT_INFO_DEFAULT);
    }

    public static PlatformInfo getInstance() {
        if (instance == null) {
            throw new IllegalStateException("PlatformInfo not initialized yet");
        }
        return instance;
    }

    // --- domain update methods ---
    public void changeGameplayInfo(String newGameplayInfo) {
        setGameplayInfo(newGameplayInfo);
        instance.addEventPlatformInfoUpdated();
    }

    public void changeNavigationInfo(String newNavigationInfo) {
        setNavigationInfo(newNavigationInfo);
        instance.addEventPlatformInfoUpdated();
    }

    public void changeAccountManagementInfo(String newAccountManagementInfo) {
        setAccountManagementInfo(newAccountManagementInfo);
        instance.addEventPlatformInfoUpdated();
    }

    // --- internal invariant-checking setters ---
    private void setGameplayInfo(String gameplayInfo) {
        requireNonBlank(gameplayInfo, "Gameplay info");
        this.gameplayInfo = gameplayInfo;
    }

    private void setNavigationInfo(String navigationInfo) {
        requireNonBlank(navigationInfo, "Navigation info");
        this.navigationInfo = navigationInfo;
    }

    private void setAccountManagementInfo(String accountManagementInfo) {
        requireNonBlank(accountManagementInfo, "Account management info");
        this.accountManagementInfo = accountManagementInfo;
    }

    private void requireNonBlank(String value, String label) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(label + " cannot be null or blank");
        }
    }

    private void addEventPlatformInfoUpdated() {
        this.getEvents().add(
                new PlatformInfoUpdatedEvent(this.getGameplayInfo(), this.getNavigationInfo(),
                        this.getAccountManagementInfo()));
    }
}
