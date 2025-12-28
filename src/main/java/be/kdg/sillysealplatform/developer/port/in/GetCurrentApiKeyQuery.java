package be.kdg.sillysealplatform.developer.port.in;

import be.kdg.sillysealplatform.developer.domain.value.DeveloperApiKey;
import be.kdg.sillysealplatform.developer.port.in.query.CurrentApiKeyQuery;

public interface GetCurrentApiKeyQuery {
    DeveloperApiKey handle(CurrentApiKeyQuery query);
}
