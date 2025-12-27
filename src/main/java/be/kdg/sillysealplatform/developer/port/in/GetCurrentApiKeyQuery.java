package be.kdg.sillysealplatform.developer.port.in;

import be.kdg.sillysealplatform.developer.domain.DeveloperApiKey;
import be.kdg.sillysealplatform.developer.port.in.query.CurrentApiKeyQuery;

import java.util.UUID;

public interface GetCurrentApiKeyQuery {
    DeveloperApiKey handle(CurrentApiKeyQuery query);
}
