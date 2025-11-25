package be.kdg.sillysealplatform.developer.domain.ports.in.command;

import be.kdg.sillysealplatform.developer.adapters.in.dto.request.MctsConfigDto;
import be.kdg.sillysealplatform.developer.domain.AdministratorId;
import be.kdg.sillysealplatform.developer.domain.GameId;

public record TriggerSelfPlayCommand(
        GameId gameId,
        AdministratorId adminId,
        Integer episodes,
        MctsConfigDto mctsConfig
) {
}
