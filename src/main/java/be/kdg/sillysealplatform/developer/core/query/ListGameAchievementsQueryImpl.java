package be.kdg.sillysealplatform.developer.core.query;

import be.kdg.sillysealplatform.developer.domain.value.Achievement;
import be.kdg.sillysealplatform.developer.domain.game.Game;
import be.kdg.sillysealplatform.developer.domain.value.id.GameId;
import be.kdg.sillysealplatform.developer.domain.value.id.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.exception.GameNotFoundException;
import be.kdg.sillysealplatform.developer.port.in.query.ListGameAchievementsQuery;
import be.kdg.sillysealplatform.developer.port.out.LoadGamePort;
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
