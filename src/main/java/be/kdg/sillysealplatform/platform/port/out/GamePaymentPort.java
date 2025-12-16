package be.kdg.sillysealplatform.platform.port.out;

import be.kdg.sillysealplatform.platform.domain.Player;
import be.kdg.sillysealplatform.platform.domain.value.Game;
import be.kdg.sillysealplatform.platform.domain.value.GamePrice;

public interface GamePaymentPort {
    String createPaymentLink(GamePrice price, Game game, Player player);
}
