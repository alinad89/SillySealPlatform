package be.kdg.sillysealplatform.platform.domain;


import be.kdg.sillysealplatform.common.events.DomainEvent;
import be.kdg.sillysealplatform.common.events.platform.OwnedGame.OwnedGameAddedEvent;
import be.kdg.sillysealplatform.common.events.platform.OwnedGame.OwnedGameMarkedAsFavouriteEvent;
import be.kdg.sillysealplatform.platform.domain.exceptions.GameAlreadyInGameLibraryException;
import be.kdg.sillysealplatform.platform.domain.exceptions.GameIsNotPresentInLibrary;
import be.kdg.sillysealplatform.platform.domain.exceptions.NonFreeGameCannotBeAddedToLibraryException;
import be.kdg.sillysealplatform.platform.domain.value.Game;
import be.kdg.sillysealplatform.platform.domain.value.GameId;
import be.kdg.sillysealplatform.platform.domain.value.GameLibraryId;
import be.kdg.sillysealplatform.platform.domain.value.OwnedGame;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Getter
public class GameLibrary {
    private GameLibraryId id;
    private List<OwnedGame> games;
    private List<DomainEvent> events = new ArrayList<>();

    private GameLibrary(GameLibraryId id, List<OwnedGame> games) {
        this.id = id;
        this.games = games;
    }

    private GameLibrary() {
        this.id = GameLibraryId.generate();
        this.games = new ArrayList<>();
    }

    public static GameLibrary create() {
        return new GameLibrary();
    }

    public static GameLibrary rehydrate(GameLibraryId id, List<OwnedGame> games) {
        return new GameLibrary(id, games);
    }

    public void addGame(Game game, GameHistory history, boolean paid) {
        log.debug("Adding game {}", game);

        if (isGameAcquired(game.id())) {
            throw new GameAlreadyInGameLibraryException("The game is already in the library");
        }

        if (game.price().amount().compareTo(BigDecimal.ZERO) == 0 || paid) {
            var convertedGame = new OwnedGame(game,false,new ArrayList<>(),history.getId());
            this.getGames().add(convertedGame);
            this.events.add(new OwnedGameAddedEvent(game.id().toString(),this.id.toString()));
        } else {
            throw new NonFreeGameCannotBeAddedToLibraryException("You have to pay for this game to add to the library");
        }
    }

    public void addGameToFavourites(GameId gameId) {
        var ownedGameToBeMarked = findOwnedGameByGameId(gameId);
        this.getGames().remove(ownedGameToBeMarked);
        var ownedGameMarkedAsFavourite = ownedGameToBeMarked.markAsFavourite();
        this.getGames().add(ownedGameMarkedAsFavourite);
        this.events.add(new OwnedGameMarkedAsFavouriteEvent(gameId.toString(),this.id.toString()));
    }

    public void removeGameFromFavourites(GameId gameId) {
        var ownedGameToBeUnmarked = findOwnedGameByGameId(gameId);
        this.getGames().remove(ownedGameToBeUnmarked);
        var ownedGameUnmarked = ownedGameToBeUnmarked.removeFavourite();
        this.getGames().add(ownedGameUnmarked);
    }

    public OwnedGame findOwnedGameByGameId(GameId gameId) {
        return this.getGames()
                .stream()
                .filter(g -> g.game().id().equals(gameId))
                .findFirst()
                .orElseThrow(() -> new GameIsNotPresentInLibrary("This user doesn't own this game to mark it as favourite"));
    }

    public boolean isGameAcquired(GameId gameId) {
        return this.getGames()
                .stream()
                .anyMatch(g -> g.game().id().equals(gameId));
    }

    public void unlockAchievement(GameId gameId, String achievementKey) {
        var ownedGame = findOwnedGameByGameId(gameId);
        var achievement = ownedGame.game().achievements()
                .stream()
                .filter(a -> a.name().equals(achievementKey))
                .findFirst()
                .orElseThrow();
        ownedGame.achievementsObtained().add(achievement.id());
    }
    public List<DomainEvent> pullEvents() {
        List<DomainEvent> copy = List.copyOf(events);
        return copy;
    }
}
