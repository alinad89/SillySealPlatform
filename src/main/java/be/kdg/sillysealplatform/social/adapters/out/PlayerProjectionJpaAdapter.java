package be.kdg.sillysealplatform.social.adapters.out;

import be.kdg.sillysealplatform.social.adapters.out.entity.mappers.PlayerProjectionJpaMapper;
import be.kdg.sillysealplatform.social.adapters.out.repository.PlayerProjectionJpaRepository;
import be.kdg.sillysealplatform.social.domain.ExternalPlayerReference;
import be.kdg.sillysealplatform.social.domain.PlayerProjection;
import be.kdg.sillysealplatform.social.domain.ids.PlayerId;
import be.kdg.sillysealplatform.social.ports.out.playerProjection.LoadPlayerProjectionPort;
import be.kdg.sillysealplatform.social.ports.out.playerProjection.SavePlayerProjectionPort;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Order(1)
@Component
@RequiredArgsConstructor
public class PlayerProjectionJpaAdapter implements LoadPlayerProjectionPort, SavePlayerProjectionPort {

    private final PlayerProjectionJpaRepository repository;

    @Override
    public Optional<PlayerProjection> findById(PlayerId id) {
        return repository.findById(id.value())
                .map(PlayerProjectionJpaMapper::fromJpa);
    }

    @Override
    public Optional<PlayerProjection> findByExternalReference(ExternalPlayerReference externalReference) {
        return repository.findByExternalReference(externalReference.value())
                .map(PlayerProjectionJpaMapper::fromJpa);
    }

    @Override
    public List<PlayerProjection> findAll() {
        return repository.findAll().stream()
                .map(PlayerProjectionJpaMapper::fromJpa)
                .toList();
    }

    @Override
    public PlayerProjection save(PlayerProjection playerProjection) {
        var entity = PlayerProjectionJpaMapper.toJpa(playerProjection);
        var saved = repository.save(entity);
        return PlayerProjectionJpaMapper.fromJpa(saved);
    }
}
