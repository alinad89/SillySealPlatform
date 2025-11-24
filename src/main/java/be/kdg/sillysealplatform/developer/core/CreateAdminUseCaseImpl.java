package be.kdg.sillysealplatform.developer.core;

import be.kdg.sillysealplatform.developer.domain.Administrator;
import be.kdg.sillysealplatform.developer.domain.ports.in.CreateAdminUseCase;
import be.kdg.sillysealplatform.developer.domain.ports.in.command.CreateAdminCommand;
import be.kdg.sillysealplatform.developer.domain.ports.out.SaveAdminPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateAdminUseCaseImpl implements CreateAdminUseCase {
     private final SaveAdminPort saveAdminPort;

    @Override
    public Administrator createAdministrator(CreateAdminCommand command) {
        Administrator admin = Administrator.create(
                command.id(),
                command.email(),
                command.sub()
        );
        return saveAdminPort.save(admin);
    }
}
