package be.kdg.sillysealplatform.developer.core.query;

import be.kdg.sillysealplatform.developer.domain.value.DeveloperApiKey;
import be.kdg.sillysealplatform.developer.domain.value.id.ExternalUserReference;
import be.kdg.sillysealplatform.developer.port.in.dto.querydto.CurrentApiKeyQuery;
import be.kdg.sillysealplatform.developer.port.in.query.GetCurrentApiKeyQuery;
import be.kdg.sillysealplatform.developer.port.out.LoadDeveloperPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GetCurrentApiKeyQueryImpl implements GetCurrentApiKeyQuery {

    private final LoadDeveloperPort loadDeveloperPort;

    @Override
    public DeveloperApiKey handle(CurrentApiKeyQuery query) {
        return loadDeveloperPort.findByExternalReference(ExternalUserReference.of(query.sub()))
                .orElseThrow()
                .getCurrentApiKey();
    }
}
