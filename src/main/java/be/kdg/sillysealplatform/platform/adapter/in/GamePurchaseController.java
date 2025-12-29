package be.kdg.sillysealplatform.platform.adapter.in;

import be.kdg.sillysealplatform.config.CustomPrincipal;
import be.kdg.sillysealplatform.platform.adapter.in.response.PaymentSessionCreatedResponse;
import be.kdg.sillysealplatform.platform.domain.value.GameId;
import be.kdg.sillysealplatform.platform.port.in.usecase.CreatePurchaseSessionUseCase;
import be.kdg.sillysealplatform.platform.port.in.dto.command.CreatePurchaseSessionCommand;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/games")
@RequiredArgsConstructor
public class GamePurchaseController {
    private final CreatePurchaseSessionUseCase createPurchaseSessionUseCase;

    @PostMapping("/{id}/purchase-session")
    public ResponseEntity<PaymentSessionCreatedResponse> createPurchaseSession(
            @AuthenticationPrincipal CustomPrincipal principal,
            @PathVariable(name = "id") String gameId
            ) {
        log.debug("Creating purchase session for game {}", gameId);
        var generatedPaymentUrl =
                createPurchaseSessionUseCase.handle(new CreatePurchaseSessionCommand(GameId.of(UUID.fromString(gameId)),
                principal.subjectId()));
        log.debug("Created purchase session: {}", generatedPaymentUrl);
        return ResponseEntity.ok(new PaymentSessionCreatedResponse(generatedPaymentUrl));
    }
}
