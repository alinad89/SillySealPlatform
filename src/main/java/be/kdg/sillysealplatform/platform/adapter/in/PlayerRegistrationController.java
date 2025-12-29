package be.kdg.sillysealplatform.platform.adapter.in;

import be.kdg.sillysealplatform.config.CustomPrincipal;
import be.kdg.sillysealplatform.platform.adapter.in.response.PlayerCreatedResponse;
import be.kdg.sillysealplatform.platform.port.in.usecase.RegisterPlayerUseCase;
import be.kdg.sillysealplatform.platform.port.in.dto.command.RegisterPlayerCommand;
import be.kdg.sillysealplatform.platform.port.out.LoadPlayerPort;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/players")
public class PlayerRegistrationController {
    private final RegisterPlayerUseCase registerPlayerUseCase;
    private final LoadPlayerPort loadPlayerPort;

    @PostMapping
    public ResponseEntity<PlayerCreatedResponse> registerPlayer(@AuthenticationPrincipal CustomPrincipal principal) {
        try {
            var registeredPlayer = registerPlayerUseCase.registerPlayer(
                    new RegisterPlayerCommand(principal.email(), principal.username(), principal.subjectId())
            );
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new PlayerCreatedResponse(registeredPlayer.getId().id().toString()));
        } catch (DataIntegrityViolationException e) {
            // Player already exists - return existing player
            var existingPlayer = loadPlayerPort.loadPlayerBySub(principal.subjectId());
            return ResponseEntity.ok(new PlayerCreatedResponse(existingPlayer.getId().id().toString()));
        }
    }
}
