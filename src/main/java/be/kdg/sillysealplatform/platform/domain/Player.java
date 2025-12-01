package be.kdg.sillysealplatform.platform.domain;

import be.kdg.sillysealplatform.platform.domain.value.PlayerId;
import lombok.Getter;

import java.util.UUID;

@Getter
public class Player {
    private PlayerId id;
    private String username;
    private String email;
    private UUID gameLibrary;
    private UUID history;
    private String sub;


    private Player(PlayerId id, String username, String email, UUID gameLibrary, UUID history, String sub) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.gameLibrary = gameLibrary;
        this.history = history;
        this.sub = sub;
    }

    private Player(String username, String email, String sub) {
        this(PlayerId.random(), username, email, UUID.randomUUID(), UUID.randomUUID(),sub);
    }

    public static Player create(String username, String email, String sub) {
        return new Player(username, email, sub);
    }

    public static Player rehydrate(PlayerId id,String username, String email, UUID gameLibrary, UUID history, String sub) {
        return new Player(id, username, email, gameLibrary, history,sub);
    }
}
