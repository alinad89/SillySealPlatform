package be.kdg.sillysealplatform.platform.adapter.out.jpa;

import be.kdg.sillysealplatform.platform.adapter.out.entity.mappers.GameProjectionJpaMapper;
import be.kdg.sillysealplatform.platform.adapter.out.repository.GameProjectionJpaRepository;
import be.kdg.sillysealplatform.platform.domain.enums.GameTags;
import be.kdg.sillysealplatform.platform.domain.exceptions.GameNotFoundException;
import be.kdg.sillysealplatform.platform.domain.value.Game;
import be.kdg.sillysealplatform.platform.domain.value.GameId;
import be.kdg.sillysealplatform.platform.port.out.LoadGamePort;
import be.kdg.sillysealplatform.platform.port.out.SaveGamePort;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;

@Order(1)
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
    public List<Game> loadAll() {
        return repository.findAll().stream()
                .map(GameProjectionJpaMapper::fromJpa)
                .toList();
    }

    @Override
    public List<Game> searchByTerm(String searchTerm) {
        String normalized = normalize(searchTerm);
        if (normalized == null) {
            return loadAll();
        }

        return repository.searchByTerm(normalized).stream()
                .map(GameProjectionJpaMapper::fromJpa)
                .toList();
    }

    @Override
    public List<Game> findByTags(List<GameTags> tags) {
        if (tags == null || tags.isEmpty()) {
            return loadAll();
        }

        var sanitizedTags = tags.stream().filter(Objects::nonNull).toList();
        if (sanitizedTags.isEmpty()) {
            return loadAll();
        }

        return repository.findByAnyTag(sanitizedTags).stream()
                .map(GameProjectionJpaMapper::fromJpa)
                .toList();
    }

    @Override
    public List<Game> searchByTermAndTags(String searchTerm, List<GameTags> tags) {
        String normalized = normalize(searchTerm);
        var sanitizedTags = tags == null ? List.<GameTags>of() : tags.stream().filter(Objects::nonNull).toList();

        if ((normalized == null) && sanitizedTags.isEmpty()) {
            return loadAll();
        }
        if (normalized == null) {
            return findByTags(sanitizedTags);
        }
        if (sanitizedTags.isEmpty()) {
            return searchByTerm(normalized);
        }

        return repository.searchByTermAndTags(normalized, sanitizedTags).stream()
                .map(GameProjectionJpaMapper::fromJpa)
                .toList();
    }

    @Override
    public Game save(Game game) {
        var saved = repository.save(GameProjectionJpaMapper.toJpa(game));
        return GameProjectionJpaMapper.fromJpa(saved);
    }

    private String normalize(String searchTerm) {
        if (searchTerm == null) {
            return null;
        }
        var trimmed = searchTerm.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}
