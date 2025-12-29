package be.kdg.sillysealplatform.developer.port.in.query;

import be.kdg.sillysealplatform.developer.domain.value.DeveloperApiKey;
import be.kdg.sillysealplatform.developer.port.in.dto.querydto.CurrentApiKeyQuery;

public interface GetCurrentApiKeyQuery {
    DeveloperApiKey handle(CurrentApiKeyQuery query);
}
