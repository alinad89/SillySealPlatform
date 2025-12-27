package be.kdg.sillysealplatform.developer.adapters.in;

import be.kdg.sillysealplatform.config.CustomPrincipal;
import be.kdg.sillysealplatform.developer.adapters.in.dto.response.CurrentApiKeyResponse;
import be.kdg.sillysealplatform.developer.adapters.in.dto.response.DeveloperResponse;
import be.kdg.sillysealplatform.developer.domain.Developer;
import be.kdg.sillysealplatform.developer.domain.DeveloperId;
import be.kdg.sillysealplatform.developer.ports.in.GetCurrentApiKeyQuery;
import be.kdg.sillysealplatform.developer.ports.in.command.CreateDeveloperCommand;
import be.kdg.sillysealplatform.developer.ports.in.CreateDeveloperUseCase;
import be.kdg.sillysealplatform.developer.ports.in.query.CurrentApiKeyQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/developers")
@RequiredArgsConstructor
public class DeveloperController {

    private final CreateDeveloperUseCase createDeveloperUseCase;
    private final GetCurrentApiKeyQuery getCurrentApiKeyQuery;

    @PostMapping
    public ResponseEntity<DeveloperResponse> createDeveloper(@AuthenticationPrincipal CustomPrincipal customPrincipal) {

        DeveloperId developerId = new DeveloperId(UUID.fromString(customPrincipal.subjectId()));
        String name  = customPrincipal.username();
        String email = customPrincipal.email();
        CreateDeveloperCommand command = new CreateDeveloperCommand(developerId, name, email);

        Developer developer = createDeveloperUseCase.createDeveloper(command);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new DeveloperResponse(developer.getId().id()));
    }

    @GetMapping("/me/api-key")
    @PreAuthorize("hasAuthority('developer')")
    public ResponseEntity<CurrentApiKeyResponse> getApiKey(@AuthenticationPrincipal CustomPrincipal customPrincipal) {
        String sub = customPrincipal.subjectId();
        var fetchedCurrentApiKey = getCurrentApiKeyQuery.handle(new CurrentApiKeyQuery(sub));
        return ResponseEntity.ok(new CurrentApiKeyResponse(fetchedCurrentApiKey.key()));
    }

}
