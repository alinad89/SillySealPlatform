// be/kdg/sillysealplatform/developer/adapter/out/GameJpaAdapter.java
package be.kdg.sillysealplatform.developer.adapter.out.jpa;

import be.kdg.sillysealplatform.developer.adapter.out.jpa.entity.mappers.GameJpaMapper;
import be.kdg.sillysealplatform.developer.adapter.out.jpa.repository.DeveloperJpaRepository;
import be.kdg.sillysealplatform.developer.adapter.out.jpa.repository.GameJpaRepository;
import be.kdg.sillysealplatform.developer.domain.value.id.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.game.Game;
import be.kdg.sillysealplatform.developer.domain.value.id.GameId;
import be.kdg.sillysealplatform.developer.port.out.DeleteGamePort;
import be.kdg.sillysealplatform.developer.port.out.LoadGamePort;
import be.kdg.sillysealplatform.developer.port.out.SaveGamePort;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Order(1)
@Component
@RequiredArgsConstructor
public class GameJpaAdapter implements SaveGamePort, LoadGamePort , DeleteGamePort {

    private final GameJpaRepository gameRepository;
    private final DeveloperJpaRepository developerRepository;

    @Override
    public Game save(Game game) {
        var entity = GameJpaMapper.toJpa(game);
        var saved = gameRepository.save(entity);
        return GameJpaMapper.fromJpa(saved);
    }

    @Override
    public Optional<Game> load(GameId id) {
        return gameRepository.findById(id.id())
                .map(GameJpaMapper::fromJpa);
    }

    @Override
    public List<Game> loadAll() {
        return gameRepository.findAll().stream()
                .map(GameJpaMapper::fromJpa)
                .toList();
    }

    @Override
    public List<Game> searchByName(String query) {
        return gameRepository.findByNameContainingIgnoreCase(query).stream()
                .map(GameJpaMapper::fromJpa)
                .toList();
    }

    @Override
    public void delete(Game game) {
        gameRepository.deleteById(game.getId().id());
    }

    @Override
    public List<Game> findByDeveloperId(DeveloperId developerId) {
        return gameRepository.findByDeveloperId(developerId.id())
                .stream()
                .map(GameJpaMapper::fromJpa)
                .toList();
    }
}
