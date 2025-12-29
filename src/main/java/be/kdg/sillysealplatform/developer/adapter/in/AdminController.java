package be.kdg.sillysealplatform.developer.adapter.in;

import be.kdg.sillysealplatform.config.CustomPrincipal;
import be.kdg.sillysealplatform.developer.adapter.in.dto.response.AdminResponse;
import be.kdg.sillysealplatform.developer.domain.Administrator;
import be.kdg.sillysealplatform.developer.domain.value.id.AdministratorId;
import be.kdg.sillysealplatform.developer.port.in.dto.command.CreateAdminCommand;
import be.kdg.sillysealplatform.developer.port.in.usecase.CreateAdminUseCase;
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

        AdministratorId administratorId = AdministratorId.of(UUID.fromString(customPrincipal.subjectId()));

        String email = customPrincipal.email();
        String sub = customPrincipal.subjectId();

        CreateAdminCommand command =
                new CreateAdminCommand(administratorId,email, sub);

        Administrator admin = createAdminUseCase.createAdministrator(command);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new AdminResponse(admin.getId().id()));
    }



}
