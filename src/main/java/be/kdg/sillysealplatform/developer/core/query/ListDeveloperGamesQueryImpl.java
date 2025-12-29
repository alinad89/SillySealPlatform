package be.kdg.sillysealplatform.developer.core.query;

import be.kdg.sillysealplatform.developer.domain.value.id.ExternalUserReference;
import be.kdg.sillysealplatform.developer.domain.game.Game;
import be.kdg.sillysealplatform.developer.port.in.query.ListDeveloperGamesQuery;
import be.kdg.sillysealplatform.developer.port.out.LoadDeveloperPort;
import be.kdg.sillysealplatform.developer.port.out.LoadGamePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListDeveloperGamesQueryImpl implements ListDeveloperGamesQuery {

    private final LoadGamePort loadGamePort;
    private final LoadDeveloperPort loadDeveloperPort;

    @Override
    public List<Game> listGamesForDeveloper(ExternalUserReference developerReference) {
        var developer = loadDeveloperPort.findByExternalReference(developerReference)
                .orElseThrow(() -> new RuntimeException("Developer not found with external reference: " + developerReference.sub()));

        return loadGamePort.findByDeveloperId(developer.getId());
    }
}