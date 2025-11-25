package be.kdg.sillysealplatform.developer.core;

import be.kdg.sillysealplatform.developer.domain.Developer;
import be.kdg.sillysealplatform.developer.ports.in.command.CreateDeveloperCommand;
import be.kdg.sillysealplatform.developer.ports.in.CreateDeveloperUseCase;
import be.kdg.sillysealplatform.developer.ports.out.SaveDeveloperPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class CreateDeveloperUseCaseImpl implements CreateDeveloperUseCase {

    private final SaveDeveloperPort saveDeveloperPort;

    @Override
    public Developer createDeveloper(CreateDeveloperCommand command) {
        Developer developer = Developer.create(command.id() ,command.name(), command.email());
        return saveDeveloperPort.save(developer);
    }

}
