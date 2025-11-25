package be.kdg.sillysealplatform.developer.adapters.in.dto.request;

public record TriggerSelfPlayRequest(
        Integer episodes,

        MctsConfigDto mctsConfig
) {

    public TriggerSelfPlayRequest {
        if (episodes == null) {
            episodes = 100;
        }
        if (mctsConfig == null) {
            mctsConfig = MctsConfigDto.defaults();
        }
    }
}
