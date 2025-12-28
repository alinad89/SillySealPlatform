package be.kdg.sillysealplatform.developer.core.usecase;

import be.kdg.sillysealplatform.developer.domain.Administrator;
import be.kdg.sillysealplatform.developer.domain.value.id.ExternalUserReference;
import be.kdg.sillysealplatform.developer.port.in.dto.command.CreateAdminCommand;
import be.kdg.sillysealplatform.developer.port.in.usecase.CreateAdminUseCase;
import be.kdg.sillysealplatform.developer.port.out.SaveAdminPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CreateAdminUseCaseImpl implements CreateAdminUseCase {

    private final List<SaveAdminPort> saveAdminPorts;

    @Override
    public Administrator createAdministrator(CreateAdminCommand command) {
        Administrator admin = Administrator.create(
                command.id(),
                command.email(),
                ExternalUserReference.of(command.sub())
        );

        for (SaveAdminPort port : saveAdminPorts) {
            port.save(admin);
        }

        return admin;
    }
}
