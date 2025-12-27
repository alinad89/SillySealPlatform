package be.kdg.sillysealplatform.developer.adapter.in.dto.request;

import be.kdg.sillysealplatform.common.events.developer.MctsConfig;

public record MctsConfigDto(
        Integer iterations,
        Double explorationC,
        String selectionStrategy,
        String expansionStrategy,
        String simulationStrategy,
        String backpropagationStrategy
) {
    public static MctsConfigDto defaults() {
        return new MctsConfigDto(
                1000,
                1.4,
                "rave",
                "progressive_widening",
                "random",
                "solver"
        );
    }

    public MctsConfig toDomain() {
        return new MctsConfig(
                iterations,
                explorationC,
                selectionStrategy,
                expansionStrategy,
                simulationStrategy,
                backpropagationStrategy
        );
    }
}
