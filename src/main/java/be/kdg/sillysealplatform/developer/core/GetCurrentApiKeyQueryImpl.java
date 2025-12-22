package be.kdg.sillysealplatform.developer.core;

import be.kdg.sillysealplatform.developer.domain.DeveloperApiKey;
import be.kdg.sillysealplatform.developer.domain.DeveloperId;
import be.kdg.sillysealplatform.developer.ports.in.GetCurrentApiKeyQuery;
import be.kdg.sillysealplatform.developer.ports.in.query.CurrentApiKeyQuery;
import be.kdg.sillysealplatform.developer.ports.out.LoadDeveloperPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GetCurrentApiKeyQueryImpl implements GetCurrentApiKeyQuery {

    private final LoadDeveloperPort loadDeveloperPort;

    @Override
    public DeveloperApiKey handle(CurrentApiKeyQuery query) {
        return loadDeveloperPort.findById(new DeveloperId(UUID.fromString(query.sub()))).orElseThrow().getCurrentApiKey();
    }
}
