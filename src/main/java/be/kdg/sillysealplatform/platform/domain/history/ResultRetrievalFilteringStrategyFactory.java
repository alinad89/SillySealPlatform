package be.kdg.sillysealplatform.platform.domain.history;

public class ResultRetrievalFilteringStrategyFactory {
    public static ResultRetrievalFilteringStrategy external() {
        return new ExternalResultRetrievalFilteringStrategy();
    }

    public static ResultRetrievalFilteringStrategy selfHosted() {
        return new SelfHostedResultRetrievalFilteringStrategy();
    }
}
