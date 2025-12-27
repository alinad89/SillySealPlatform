package be.kdg.sillysealplatform.common.events.developer;

//MCTS configuration for self-play episodes.
public record MctsConfig(
        Integer iterations,
        Double explorationC,
        String selectionStrategy,
        String expansionStrategy,
        String simulationStrategy,
        String backpropagationStrategy
) {
    //default MCTS config
    public static MctsConfig defaults() {
        return new MctsConfig(
                1000,                      // iterations
                1.4,                       // explorationC
                "rave",                    // selectionStrategy
                "progressive_widening",    // expansionStrategy
                "random",                  // simulationStrategy
                "solver"                   // backpropagationStrategy
        );
    }


    public void validate() {
        if (iterations != null && iterations < 1) {
            throw new IllegalArgumentException("iterations must be at least 1");
        }
        if (explorationC != null && explorationC < 0) {
            throw new IllegalArgumentException("explorationC must be non-negative");
        }
    }
}
