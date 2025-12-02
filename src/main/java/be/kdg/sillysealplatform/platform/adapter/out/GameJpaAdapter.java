package be.kdg.sillysealplatform.platform.adapter.out;

import be.kdg.sillysealplatform.platform.adapter.out.entity.mappers.GameProjectionJpaMapper;
import be.kdg.sillysealplatform.platform.adapter.out.repository.GameProjectionJpaRepository;
import be.kdg.sillysealplatform.platform.domain.value.Game;
import be.kdg.sillysealplatform.platform.domain.value.GameId;
import be.kdg.sillysealplatform.platform.port.out.LoadGamePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component("platformGameJpaAdapter")
@RequiredArgsConstructor
public class GameJpaAdapter implements LoadGamePort {

    private final GameProjectionJpaRepository repository;

    @Override
    public Game loadById(GameId gameId) {
        return repository.findById(gameId.id())
                .map(GameProjectionJpaMapper::fromJpa)
                .orElseThrow();
    }
}
