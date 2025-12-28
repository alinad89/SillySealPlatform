package be.kdg.sillysealplatform.platform.adapter.in;


import be.kdg.sillysealplatform.platform.domain.exceptions.PaymentFailedException;
import be.kdg.sillysealplatform.platform.domain.value.GameId;
import be.kdg.sillysealplatform.platform.domain.value.PlayerId;
import be.kdg.sillysealplatform.platform.port.in.usecase.ConfirmGamePurchaseUseCase;
import be.kdg.sillysealplatform.platform.port.in.dto.command.ConfirmGamePurchaseCommand;
import com.nimbusds.jose.shaded.gson.JsonObject;
import com.nimbusds.jose.shaded.gson.JsonParser;
import com.stripe.exception.SignatureVerificationException;
import com.stripe.model.Event;
import com.stripe.model.checkout.Session;
import com.stripe.net.Webhook;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/webhooks/stripe")
@Slf4j
public class StripeWebhookAdapter {
    @Value("${stripe.webhook.secret.key}")
    private String stripeSecretKey;

    private final ConfirmGamePurchaseUseCase confirmGamePurchaseUseCase;

    @PostMapping
    public ResponseEntity<Void> handleStripeWebhooks(@RequestBody String payload,
                                                     @RequestHeader("Stripe-Signature") String sigHeader) {
        Event event = constructEvent(payload,sigHeader);

        log.debug("Received Stripe event: {}", event.getType());
        if ("checkout.session.completed".equals(event.getType())) {
            handleCheckoutSessionCompleteEvent(payload);
        }
        return ResponseEntity.ok().build();
    }

    private Event constructEvent(String payload, String sigHeader) {
        try {
            return Webhook.constructEvent(payload, sigHeader, stripeSecretKey);
        } catch (SignatureVerificationException e) {
            log.error("⚠️  Webhook signature verification failed.", e);
            throw new PaymentFailedException("Payment event processing failed");
        }
    }

    private void handleCheckoutSessionCompleteEvent(String payload) {
        try {
            JsonObject json = JsonParser.parseString(payload).getAsJsonObject();
            String sessionId = json
                    .getAsJsonObject("data")
                    .getAsJsonObject("object")
                    .get("id")
                    .getAsString();

            log.debug("📦 Session ID from payload: {}", sessionId);

            Session session = Session.retrieve(sessionId);
            PlayerId playerId = PlayerId.of(UUID.fromString(session.getMetadata().get("playerId")));
            GameId gameId = GameId.of(UUID.fromString(session.getMetadata().get("gameId")));
            confirmGamePurchaseUseCase.handle(new ConfirmGamePurchaseCommand(playerId, gameId));

        } catch (Exception e) {
            throw new PaymentFailedException("❌ Error handling checkout.session.completed; Error: " + e.getMessage());
        }
    }
}
