package be.kdg.sillysealplatform.developer.adapter.out.jpa;

import be.kdg.sillysealplatform.developer.adapter.out.jpa.entity.mappers.DeveloperJpaMapper;
import be.kdg.sillysealplatform.developer.adapter.out.jpa.repository.DeveloperJpaRepository;
import be.kdg.sillysealplatform.developer.domain.Developer;
import be.kdg.sillysealplatform.developer.domain.value.id.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.value.id.ExternalUserReference;
import be.kdg.sillysealplatform.developer.port.out.LoadDeveloperPort;
import be.kdg.sillysealplatform.developer.port.out.SaveDeveloperPort;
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
    public Optional<Developer> findByExternalReference(ExternalUserReference externalReference) {
        return repository.findByExternalReference(externalReference.sub())
                .map(DeveloperJpaMapper::fromJpa);
    }


    @Override
    public Developer save(Developer developer) {
        var entity = DeveloperJpaMapper.toJpa(developer);
        var saved = repository.save(entity);
        return DeveloperJpaMapper.fromJpa(saved);

    }
}
