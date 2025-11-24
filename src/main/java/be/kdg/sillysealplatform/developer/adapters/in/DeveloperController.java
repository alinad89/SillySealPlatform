package be.kdg.sillysealplatform.developer.adapters.in;

import be.kdg.sillysealplatform.developer.adapters.in.dto.response.DeveloperResponse;
import be.kdg.sillysealplatform.developer.domain.Developer;
import be.kdg.sillysealplatform.developer.domain.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.GameId;
import be.kdg.sillysealplatform.developer.domain.GameTags;
import be.kdg.sillysealplatform.developer.domain.ports.in.EditGameUseCase;
import be.kdg.sillysealplatform.developer.domain.ports.in.command.CreateDeveloperCommand;
import be.kdg.sillysealplatform.developer.domain.ports.in.CreateDeveloperUseCase;
import be.kdg.sillysealplatform.developer.domain.ports.in.command.EditGameCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/developers")
@RequiredArgsConstructor
public class DeveloperController {

    private final CreateDeveloperUseCase createDeveloperUseCase;

    @PostMapping
    public ResponseEntity<DeveloperResponse> createDeveloper() {

        DeveloperId developerId = new DeveloperId(UUID.fromString("7a692af1-e43a-43ae-8a67-4c10f348e47e"));
        String name  = "Temp Developer";
        String email = "temp.developer@example.com";
        CreateDeveloperCommand command = new CreateDeveloperCommand(developerId, name, email);

        Developer developer = createDeveloperUseCase.createDeveloper(command);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new DeveloperResponse(developer.getId().id()));
    }


}
