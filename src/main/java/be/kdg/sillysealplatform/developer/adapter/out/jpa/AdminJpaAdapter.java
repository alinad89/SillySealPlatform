package be.kdg.sillysealplatform.developer.adapter.out.jpa;

import be.kdg.sillysealplatform.developer.adapter.out.jpa.entity.AdministratorJpaEntity;
import be.kdg.sillysealplatform.developer.adapter.out.jpa.entity.mappers.AdminJpaMapper;
import be.kdg.sillysealplatform.developer.adapter.out.jpa.repository.AdminJpaRepository;
import be.kdg.sillysealplatform.developer.domain.Administrator;
import be.kdg.sillysealplatform.developer.domain.value.id.AdministratorId;
import be.kdg.sillysealplatform.developer.domain.value.id.ExternalUserReference;
import be.kdg.sillysealplatform.developer.port.out.LoadAdminPort;
import be.kdg.sillysealplatform.developer.port.out.SaveAdminPort;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Order(1)
@Service
@RequiredArgsConstructor
public class AdminJpaAdapter implements LoadAdminPort, SaveAdminPort {

    private final AdminJpaRepository repository;


    @Override
    public Optional<Administrator> findById(AdministratorId id) {
        return repository.findById(id.id())
                .map(AdminJpaMapper::toDomain);
    }

    @Override
    public Optional<Administrator> findByExternalReference(ExternalUserReference externalReference) {
        return repository.findBySub(externalReference.sub())
                .map(AdminJpaMapper::toDomain);
    }

    @Override
    public Administrator save(Administrator admin) {
        AdministratorJpaEntity entity = AdminJpaMapper.toJpa(admin);
        AdministratorJpaEntity saved = repository.save(entity);
        return AdminJpaMapper.toDomain(saved);
    }
}
