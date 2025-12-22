package be.kdg.sillysealplatform.developer.ports.in;

import be.kdg.sillysealplatform.developer.domain.DeveloperApiKey;
import be.kdg.sillysealplatform.developer.ports.in.query.CurrentApiKeyQuery;

import java.util.UUID;

public interface GetCurrentApiKeyQuery {
    DeveloperApiKey handle(CurrentApiKeyQuery query);
}
