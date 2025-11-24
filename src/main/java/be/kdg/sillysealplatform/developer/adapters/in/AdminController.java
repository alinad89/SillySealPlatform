package be.kdg.sillysealplatform.developer.adapters.in;

import be.kdg.sillysealplatform.developer.adapters.in.dto.response.AdminResponse;
import be.kdg.sillysealplatform.developer.core.CreateAdminUseCaseImpl;
import be.kdg.sillysealplatform.developer.domain.Administrator;
import be.kdg.sillysealplatform.developer.domain.AdministratorId;
import be.kdg.sillysealplatform.developer.domain.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.ports.in.CreateAdminUseCase;
import be.kdg.sillysealplatform.developer.domain.ports.in.command.CreateAdminCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/admins")
@RequiredArgsConstructor
public class AdminController {

    private final CreateAdminUseCase createAdminUseCase;


    @PostMapping
    public ResponseEntity<AdminResponse> createAdministrator() {

        // TODO later: derive from Keycloak token
        AdministratorId administratorId = new AdministratorId(UUID.fromString("eea29979-9a03-45a5-99ed-1b04b3e65996"));

        String email = "admin@sillyseal.dev";
        String sub = "dummy-sub-for-now";

        CreateAdminCommand command =
                new CreateAdminCommand(administratorId,email, sub);

        Administrator admin = createAdminUseCase.createAdministrator(command);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new AdminResponse(admin.getId().id()));
    }



}
