// be/kdg/sillysealplatform/developer/adapters/out/GameJpaAdapter.java
package be.kdg.sillysealplatform.developer.adapters.out;

import be.kdg.sillysealplatform.developer.adapters.out.entity.DeveloperJpaEntity;
import be.kdg.sillysealplatform.developer.adapters.out.entity.mappers.GameJpaMapper;
import be.kdg.sillysealplatform.developer.adapters.out.repository.DeveloperJpaRepository;
import be.kdg.sillysealplatform.developer.adapters.out.repository.GameJpaRepository;
import be.kdg.sillysealplatform.developer.domain.Game;
import be.kdg.sillysealplatform.developer.domain.GameId;
import be.kdg.sillysealplatform.developer.domain.ports.out.LoadGamePort;
import be.kdg.sillysealplatform.developer.domain.ports.out.SaveGamePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class GameJpaAdapter implements SaveGamePort, LoadGamePort {

    private final GameJpaRepository gameRepository;
    private final DeveloperJpaRepository developerRepository;

    @Override
    public Game save(Game game) {
        UUID developerId = game.getDeveloper().id();
        DeveloperJpaEntity developerEntity = developerRepository.findById(developerId)
                .orElseThrow(() -> new IllegalStateException("Developer JPA entity not found for id " + developerId));

        var entity = GameJpaMapper.toJpa(game, developerEntity);
        var saved = gameRepository.save(entity);
        return GameJpaMapper.fromJpa(saved);
    }

    @Override
    public Optional<Game> load(GameId id) {
        return gameRepository.findById(id.id())
                .map(GameJpaMapper::fromJpa);
    }
}
