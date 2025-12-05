package be.kdg.sillysealplatform.platform.domain.lobby;

public class GameStartStrategyFactory {
    public static GameStartStrategy external() {
        return new ExternalGameStartStrategy();
    }
    public static GameStartStrategy selfHosted() {
        return new SelfHostedGameStartStrategy();
    }
}
