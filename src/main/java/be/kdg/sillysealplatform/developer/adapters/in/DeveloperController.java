package be.kdg.sillysealplatform.developer.adapters.in;

import be.kdg.sillysealplatform.developer.adapters.in.dto.request.CreateDeveloperRequest;
import be.kdg.sillysealplatform.developer.adapters.in.dto.response.DeveloperResponse;
import be.kdg.sillysealplatform.developer.domain.Developer;
import be.kdg.sillysealplatform.developer.domain.commands.CreateDeveloperCommand;
import be.kdg.sillysealplatform.developer.domain.ports.in.DeveloperUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/developers")
@RequiredArgsConstructor
public class DeveloperController {

    private final DeveloperUseCase developerUseCase;

    @PostMapping
    public ResponseEntity<DeveloperResponse> createDeveloper(@RequestBody CreateDeveloperRequest request) {
        CreateDeveloperCommand command = new CreateDeveloperCommand(request.name(), request.email());
        Developer developer = developerUseCase.createDeveloper(command);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new DeveloperResponse(developer.getId().id()));
    }
}
