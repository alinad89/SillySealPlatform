package be.kdg.sillysealplatform.platform.domain;

import be.kdg.sillysealplatform.platform.domain.value.Game;
import be.kdg.sillysealplatform.platform.domain.value.GameLibraryId;
import be.kdg.sillysealplatform.platform.domain.value.OwnedGame;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class GameLibrary {
    private GameLibraryId id;
    private List<OwnedGame> games;

    private GameLibrary(GameLibraryId id, List<OwnedGame> games) {
        this.id = id;
        this.games = games;
    }

    private GameLibrary() {
        this.id = GameLibraryId.random();
        this.games = new ArrayList<>();
    }

    public static GameLibrary create() {
        return new GameLibrary();
    }

    public static GameLibrary rehydrate(GameLibraryId id, List<OwnedGame> games) {
        return new GameLibrary(id, games);
    }

    public void addGame(Game game) {
        var convertedGame = new OwnedGame(game,false,new ArrayList<>());
        games.add(convertedGame);
    }
}
