package be.kdg.sillysealplatform.platform.adapter.out;

import be.kdg.sillysealplatform.platform.adapter.out.entity.mappers.GameHistoryJpaMapper;
import be.kdg.sillysealplatform.platform.adapter.out.repository.GameHistoryJpaRepository;
import be.kdg.sillysealplatform.platform.domain.GameHistory;
import be.kdg.sillysealplatform.platform.domain.value.GameSessionId;
import be.kdg.sillysealplatform.platform.port.out.LoadGameHistoryPort;
import be.kdg.sillysealplatform.platform.port.out.SaveGameHistoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GameHistoryJpaAdapter implements SaveGameHistoryPort, LoadGameHistoryPort {

    private final GameHistoryJpaRepository gameHistoryJpaRepository;

    @Override
    public GameHistory save(GameHistory gameHistory) {
        var saved = gameHistoryJpaRepository.save(GameHistoryJpaMapper.toJpa(gameHistory));
        return GameHistoryJpaMapper.fromJpa(saved);
    }

    @Override
    public GameHistory loadByGameSessionId(GameSessionId gameSessionId) {
        return gameHistoryJpaRepository.findBySessionId(gameSessionId.id())
                .map(GameHistoryJpaMapper::fromJpa)
                .orElseThrow();
    }
}
