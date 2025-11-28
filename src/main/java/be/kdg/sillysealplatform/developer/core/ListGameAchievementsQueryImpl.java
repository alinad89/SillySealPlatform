package be.kdg.sillysealplatform.developer.core;

import be.kdg.sillysealplatform.developer.domain.Achievement;
import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.domain.GameId;
import be.kdg.sillysealplatform.developer.domain.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.exception.GameNotFoundException;
import be.kdg.sillysealplatform.developer.ports.in.query.ListGameAchievementsQuery;
import be.kdg.sillysealplatform.developer.ports.out.LoadGamePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListGameAchievementsQueryImpl implements ListGameAchievementsQuery {

    private final LoadGamePort loadGamePort;

    @Override
    public List<Achievement> list(GameId gameId, DeveloperId developerId) {

        Game game = loadGamePort.load(gameId)
                .orElseThrow(() -> new GameNotFoundException(gameId));

        game.ensureOwnedBy(developerId);

        return game.getAchievements();
    }
}
