package be.kdg.sillysealplatform.common.events.platform;

import java.math.BigDecimal;

public record GamePricePayload(
        BigDecimal amount
) {
}
