package be.kdg.sillysealplatform.platform.domain;

import java.util.List;
import java.util.UUID;

public class Player {
    private UUID id;
    private String username;
    private String email;
    private UUID gameLibrary;
    private List<UUID> achievementUnlocked;
}
