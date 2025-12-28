package be.kdg.sillysealplatform.developer.adapter.in;

import be.kdg.sillysealplatform.config.CustomPrincipal;
import be.kdg.sillysealplatform.developer.adapter.in.dto.response.CurrentApiKeyResponse;
import be.kdg.sillysealplatform.developer.adapter.in.dto.response.DeveloperResponse;
import be.kdg.sillysealplatform.developer.domain.Developer;
import be.kdg.sillysealplatform.developer.domain.value.id.ExternalUserReference;
import be.kdg.sillysealplatform.developer.port.in.dto.command.CreateDeveloperCommand;
import be.kdg.sillysealplatform.developer.port.in.dto.querydto.CurrentApiKeyQuery;
import be.kdg.sillysealplatform.developer.port.in.query.GetCurrentApiKeyQuery;
import be.kdg.sillysealplatform.developer.port.in.usecase.CreateDeveloperUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/developers")
@RequiredArgsConstructor
public class DeveloperController {

    private final CreateDeveloperUseCase createDeveloperUseCase;
    private final GetCurrentApiKeyQuery getCurrentApiKeyQuery;

    @PostMapping
    public ResponseEntity<DeveloperResponse> createDeveloper(@AuthenticationPrincipal CustomPrincipal customPrincipal) {

        String name  = customPrincipal.username();
        String email = customPrincipal.email();
        CreateDeveloperCommand command = new CreateDeveloperCommand(
                ExternalUserReference.of(customPrincipal.subjectId()),
                name,
                email
        );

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
