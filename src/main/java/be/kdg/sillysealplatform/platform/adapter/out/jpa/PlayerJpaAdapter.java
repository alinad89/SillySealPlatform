package be.kdg.sillysealplatform.platform.adapter.out.jpa;

import be.kdg.sillysealplatform.platform.adapter.out.entity.mappers.PlayerJpaMapper;
import be.kdg.sillysealplatform.platform.adapter.out.repository.PlayerJpaRepository;
import be.kdg.sillysealplatform.platform.domain.Player;
import be.kdg.sillysealplatform.platform.domain.value.PlayerId;
import be.kdg.sillysealplatform.platform.port.out.LoadPlayerPort;
import be.kdg.sillysealplatform.platform.port.out.SavePlayerPort;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;

@Order(1)
@Component
@RequiredArgsConstructor
public class PlayerJpaAdapter implements LoadPlayerPort, SavePlayerPort {

    private final PlayerJpaRepository repository;

    @Override
    public Player loadPlayerById(PlayerId playerId) {
        return repository.findById(playerId.id())
                .map(PlayerJpaMapper::fromJpa)
                .orElseThrow();
    }

    @Override
    public Player loadPlayerBySub(String sub) {
        return repository.findBySub(sub)
                .map(PlayerJpaMapper::fromJpa)
                .orElseThrow();
    }

    @Override
    public List<Player> loadAllPlayersExceptCurrentByUsername(Player currentPlayer, String username) {
        var currentPlayerId = currentPlayer.getId().id();

        var players = (username != null && !username.isBlank())
                ? repository.findByUsernameContainingIgnoreCaseAndIdNot(username, currentPlayerId)
                : repository.findByIdNot(currentPlayerId);

        return players.stream()
                .map(PlayerJpaMapper::fromJpa)
                .toList();
    }

    @Override
    public Player save(Player player) {
        var saved = repository.save(PlayerJpaMapper.toJpa(player));
        return PlayerJpaMapper.fromJpa(saved);
    }
}
