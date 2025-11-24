package be.kdg.sillysealplatform.developer.adapters.in;

import be.kdg.sillysealplatform.developer.adapters.in.dto.response.DeveloperResponse;
import be.kdg.sillysealplatform.developer.domain.Developer;
import be.kdg.sillysealplatform.developer.domain.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.ports.in.command.CreateDeveloperCommand;
import be.kdg.sillysealplatform.developer.domain.ports.in.CreateDeveloperUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/developers")
@RequiredArgsConstructor
public class DeveloperController {

    private final CreateDeveloperUseCase createDeveloperUseCase;

    @PostMapping
    public ResponseEntity<DeveloperResponse> createDeveloper() {

        DeveloperId developerId = new DeveloperId(UUID.fromString("faac98b4-6905-41c3-b913-3a724f678bdc"));
        String name  = "Temp Developer";
        String email = "temp.developer@example.com";
        CreateDeveloperCommand command = new CreateDeveloperCommand(developerId, name, email);

        Developer developer = createDeveloperUseCase.createDeveloper(command);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new DeveloperResponse(developer.getId().id()));
    }
}
