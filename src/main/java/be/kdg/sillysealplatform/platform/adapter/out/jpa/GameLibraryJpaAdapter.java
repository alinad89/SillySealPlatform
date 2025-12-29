package be.kdg.sillysealplatform.platform.adapter.out.jpa;

import be.kdg.sillysealplatform.platform.adapter.out.entity.mappers.GameLibraryJpaMapper;
import be.kdg.sillysealplatform.platform.adapter.out.repository.GameLibraryJpaRepository;
import be.kdg.sillysealplatform.platform.adapter.out.repository.PlayerJpaRepository;
import be.kdg.sillysealplatform.platform.domain.GameLibrary;
import be.kdg.sillysealplatform.platform.domain.value.PlayerId;
import be.kdg.sillysealplatform.platform.port.out.LoadGameLibraryPort;
import be.kdg.sillysealplatform.platform.port.out.SaveGameLibraryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Order(1)
@Component
@RequiredArgsConstructor
public class GameLibraryJpaAdapter implements SaveGameLibraryPort, LoadGameLibraryPort {

    private final GameLibraryJpaRepository gameLibraryRepository;
    private final PlayerJpaRepository playerRepository;

    @Override
    public GameLibrary loadByOwner(PlayerId ownerId) {
        var player = playerRepository.findById(ownerId.id())
                .orElseThrow();

        var gameLibrary = gameLibraryRepository.findWithGamesById(player.getGameLibrary())
                .orElseThrow();

        return GameLibraryJpaMapper.fromJpa(gameLibrary);
    }

    @Override
    public Optional<GameLibrary> save(GameLibrary gameLibrary) {
        var saved = gameLibraryRepository.save(GameLibraryJpaMapper.toJpa(gameLibrary));
        return Optional.ofNullable(GameLibraryJpaMapper.fromJpa(saved));
    }
}
