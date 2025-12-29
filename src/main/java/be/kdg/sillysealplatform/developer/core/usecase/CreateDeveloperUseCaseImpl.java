package be.kdg.sillysealplatform.developer.core.usecase;

import be.kdg.sillysealplatform.developer.domain.Developer;
import be.kdg.sillysealplatform.developer.port.in.dto.command.CreateDeveloperCommand;
import be.kdg.sillysealplatform.developer.port.in.usecase.CreateDeveloperUseCase;
import be.kdg.sillysealplatform.developer.port.out.IdentityRolePort;
import be.kdg.sillysealplatform.developer.port.out.LoadDeveloperPort;
import be.kdg.sillysealplatform.developer.port.out.SaveDeveloperPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class CreateDeveloperUseCaseImpl implements CreateDeveloperUseCase {

    private final SaveDeveloperPort saveDeveloperPort;
    private final LoadDeveloperPort loadDeveloperPort;
    private final IdentityRolePort identityRolePort;

    @Override
    public Developer createDeveloper(CreateDeveloperCommand command) {
        var existingDeveloper = loadDeveloperPort.findByExternalReference(command.externalReference());
        if (existingDeveloper.isPresent()) {
            identityRolePort.assignRealmRoleToUser(
                    command.externalReference().sub(),
                    "developer"
            );
            return existingDeveloper.get();
        }

        Developer developer = Developer.create(
                command.externalReference(),
                command.name(),
                command.email()
        );
        identityRolePort.assignRealmRoleToUser(
                command.externalReference().sub(),
                "developer"
        );
        return saveDeveloperPort.save(developer);
    }

}
