package be.kdg.sillysealplatform.developer.core;

import be.kdg.sillysealplatform.developer.domain.Developer;
import be.kdg.sillysealplatform.developer.domain.ports.in.GetDeveloperByEmailQuery;
import be.kdg.sillysealplatform.developer.domain.ports.in.query.GetDeveloperByEmail;
import be.kdg.sillysealplatform.developer.domain.ports.out.LoadDeveloperPort;
import be.kdg.sillysealplatform.developer.domain.ports.out.SaveDeveloperPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class GetDeveloperMyEmailQueryImpl implements GetDeveloperByEmailQuery {


    private final LoadDeveloperPort loadDeveloperPort;
    private final SaveDeveloperPort saveDeveloperPort;

    @Override
    @Transactional
    public Developer getDeveloperByEmail(GetDeveloperByEmail query) {
        return loadDeveloperPort.findByEmail(query.email())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Developer not found with email: " + query.email()
                ));
    }
}
