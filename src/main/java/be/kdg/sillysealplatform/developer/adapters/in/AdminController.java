package be.kdg.sillysealplatform.developer.adapters.in;

import be.kdg.sillysealplatform.config.CustomPrincipal;
import be.kdg.sillysealplatform.developer.adapters.in.dto.response.AdminResponse;
import be.kdg.sillysealplatform.developer.domain.Administrator;
import be.kdg.sillysealplatform.developer.domain.AdministratorId;
import be.kdg.sillysealplatform.developer.ports.in.CreateAdminUseCase;
import be.kdg.sillysealplatform.developer.ports.in.command.CreateAdminCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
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
    @PreAuthorize("hasAuthority('admin')")
    public ResponseEntity<AdminResponse> createAdministrator(@AuthenticationPrincipal CustomPrincipal customPrincipal) {

        AdministratorId administratorId = new AdministratorId(UUID.fromString(customPrincipal.subjectId()));

        String email = customPrincipal.email();
        String sub = customPrincipal.subjectId();

        CreateAdminCommand command =
                new CreateAdminCommand(administratorId,email, sub);

        Administrator admin = createAdminUseCase.createAdministrator(command);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new AdminResponse(admin.getId().id()));
    }



}
