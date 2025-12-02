package be.kdg.sillysealplatform.platform.adapter.out;

import be.kdg.sillysealplatform.platform.adapter.out.entity.mappers.GameProjectionJpaMapper;
import be.kdg.sillysealplatform.platform.adapter.out.repository.GameProjectionJpaRepository;
import be.kdg.sillysealplatform.platform.domain.value.Game;
import be.kdg.sillysealplatform.platform.port.out.SaveGamePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GameSaveJpaAdapter implements SaveGamePort {

    private final GameProjectionJpaRepository repository;

    @Override
    public Game save(Game game) {
        var saved = repository.save(GameProjectionJpaMapper.toJpa(game));
        return GameProjectionJpaMapper.fromJpa(saved);
    }
}
