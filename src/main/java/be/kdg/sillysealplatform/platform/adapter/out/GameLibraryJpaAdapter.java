package be.kdg.sillysealplatform.platform.adapter.out;

import be.kdg.sillysealplatform.platform.adapter.out.entity.mappers.GameLibraryJpaMapper;
import be.kdg.sillysealplatform.platform.adapter.out.repository.GameLibraryJpaRepository;
import be.kdg.sillysealplatform.platform.domain.GameLibrary;
import be.kdg.sillysealplatform.platform.port.out.SaveGameLibraryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class GameLibraryJpaAdapter implements SaveGameLibraryPort {

    private final GameLibraryJpaRepository repository;

    @Override
    public Optional<GameLibrary> save(GameLibrary gameLibrary) {
        var saved = repository.save(GameLibraryJpaMapper.toJpa(gameLibrary));
        return Optional.ofNullable(GameLibraryJpaMapper.fromJpa(saved));
    }
}
