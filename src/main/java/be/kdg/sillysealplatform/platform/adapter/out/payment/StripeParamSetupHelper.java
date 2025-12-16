package be.kdg.sillysealplatform.platform.adapter.out.payment;

import com.stripe.param.checkout.SessionCreateParams;
import org.springframework.beans.factory.annotation.Value;

import java.math.BigDecimal;
import java.util.UUID;

public class StripeParamSetupHelper {

    @Value("${frontend.url}")
    private static String frontendDomainName;

    public static SessionCreateParams createStripeSessionParams(BigDecimal price, UUID playerId, UUID gameId,
                                                                String gameName) {
        return SessionCreateParams.builder()
                .setMode(SessionCreateParams.Mode.PAYMENT)
                .setSuccessUrl(frontendDomainName + "/") // Redirect on success
                .setCancelUrl(frontendDomainName + "/error")   // Redirect on cancel
                .addLineItem(
                        SessionCreateParams.LineItem.builder()
                                .setQuantity(1L)
                                .setPriceData(
                                        SessionCreateParams.LineItem.PriceData.builder()
                                                .setCurrency("eur")
                                                .setUnitAmount(((long) (price.doubleValue()*100)))
                                                .setProductData(
                                                        SessionCreateParams.LineItem.PriceData.ProductData.builder()
                                                                .setName("Buying " + gameName)
                                                                .build()
                                                )
                                                .build()
                                )
                                .build()
                )
                .putMetadata("playerId", playerId.toString())
                .putMetadata("gameId", gameId.toString())
                .build();

    }
}
