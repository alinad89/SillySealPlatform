package be.kdg.sillysealplatform.platform.adapter.out;

import be.kdg.sillysealplatform.platform.adapter.out.entity.mappers.GameProjectionJpaMapper;
import be.kdg.sillysealplatform.platform.adapter.out.repository.GameProjectionJpaRepository;
import be.kdg.sillysealplatform.platform.domain.exceptions.GameNotFoundException;
import be.kdg.sillysealplatform.platform.domain.value.Game;
import be.kdg.sillysealplatform.platform.domain.value.GameId;
import be.kdg.sillysealplatform.platform.port.out.LoadGamePort;
import be.kdg.sillysealplatform.platform.port.out.SaveGamePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component("platformGameJpaAdapter")
@RequiredArgsConstructor
public class GameJpaAdapter implements LoadGamePort, SaveGamePort {

    private final GameProjectionJpaRepository repository;

    @Override
    public Game loadById(GameId gameId) {
        return repository.findById(gameId.id())
                .map(GameProjectionJpaMapper::fromJpa)
                .orElseThrow(() -> new GameNotFoundException(gameId));
    }

    @Override
    public Game save(Game game) {
        var saved = repository.save(GameProjectionJpaMapper.toJpa(game));
        return GameProjectionJpaMapper.fromJpa(saved);
    }
}
