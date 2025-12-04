package be.kdg.sillysealplatform.chessanticorruption.port.in;

import be.kdg.sillysealplatform.chessanticorruption.domain.messages.GameRegisteredMessage;

public interface GameRegisteredIngestionPort {

    void process(GameRegisteredMessage message);
}
