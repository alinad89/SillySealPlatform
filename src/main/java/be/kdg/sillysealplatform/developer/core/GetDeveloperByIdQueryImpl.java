package be.kdg.sillysealplatform.developer.core;

import be.kdg.sillysealplatform.developer.domain.Developer;
import be.kdg.sillysealplatform.developer.domain.ports.in.GetDeveloperByIdQuery;
import be.kdg.sillysealplatform.developer.domain.ports.in.query.GetDeveloperById;
import be.kdg.sillysealplatform.developer.domain.ports.out.LoadDeveloperPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class GetDeveloperByIdQueryImpl implements GetDeveloperByIdQuery {

    private final LoadDeveloperPort loadDeveloperPort;

    @Override
    @Transactional
    public Developer getDeveloperById(GetDeveloperById query) {
        return loadDeveloperPort.findById(query.developerId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Developer not found with id: " + query.developerId().id()
                ));
    }
}
