package be.kdg.sillysealplatform.platform.adapter.out.payment;

import be.kdg.sillysealplatform.platform.domain.Player;
import be.kdg.sillysealplatform.platform.domain.exceptions.PaymentFailedException;
import be.kdg.sillysealplatform.platform.domain.value.Game;
import be.kdg.sillysealplatform.platform.domain.value.GamePrice;
import be.kdg.sillysealplatform.platform.port.out.GamePaymentPort;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;


@Component
@RequiredArgsConstructor
public class StripeGamePaymentAdapter implements GamePaymentPort {

    @Value("${stripe.secret.key}")
    private String secretKey;
    private final StripeParamSetupHelper stripeParamSetupHelper;

    @Override
    public String createPaymentLink(Game game, Player player) {
        Stripe.apiKey = secretKey;
        var params = stripeParamSetupHelper.createStripeSessionParams(game.price().amount(), player.getId().id(),
                game.id().id(), game.name());

        try {
            Session session = Session.create(params);
            return session.getUrl();
        } catch (StripeException e) {
            throw new PaymentFailedException(e.getMessage());
        }
    }
}
