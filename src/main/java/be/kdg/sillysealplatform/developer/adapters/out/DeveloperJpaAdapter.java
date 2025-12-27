package be.kdg.sillysealplatform.developer.adapters.out;

import be.kdg.sillysealplatform.developer.adapters.out.entity.mappers.DeveloperJpaMapper;
import be.kdg.sillysealplatform.developer.adapters.out.repository.DeveloperJpaRepository;
import be.kdg.sillysealplatform.developer.domain.Developer;
import be.kdg.sillysealplatform.developer.domain.DeveloperId;
import be.kdg.sillysealplatform.developer.ports.out.LoadDeveloperPort;
import be.kdg.sillysealplatform.developer.ports.out.SaveDeveloperPort;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Order(1)
@Component
@RequiredArgsConstructor
public class DeveloperJpaAdapter implements LoadDeveloperPort, SaveDeveloperPort {

    private final DeveloperJpaRepository repository;

    @Override
    public Optional<Developer> findById(DeveloperId id) {
        return repository.findById(id.id())
                .map(DeveloperJpaMapper::fromJpa);
    }
    @Override
    public Optional<Developer> findByEmail(String email) {
        return repository.findByEmail(email)
                .map(DeveloperJpaMapper::fromJpa);
    }


    @Override
    public Developer save(Developer developer) {
        var entity = DeveloperJpaMapper.toJpa(developer);
        var saved = repository.save(entity);
        return DeveloperJpaMapper.fromJpa(saved);

    }
}
