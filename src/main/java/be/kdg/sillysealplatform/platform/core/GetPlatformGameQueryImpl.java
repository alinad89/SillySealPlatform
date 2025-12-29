package be.kdg.sillysealplatform.platform.core;

import be.kdg.sillysealplatform.platform.domain.value.Game;
import be.kdg.sillysealplatform.platform.domain.value.GameId;
import be.kdg.sillysealplatform.platform.port.in.query.GetPlatformGameQuery;
import be.kdg.sillysealplatform.platform.port.in.dto.querydto.FindPlatformGameQuery;
import be.kdg.sillysealplatform.platform.port.out.LoadGamePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GetPlatformGameQueryImpl implements GetPlatformGameQuery {
    private final LoadGamePort loadGamePort;

    @Override
    public Game get(FindPlatformGameQuery query) {
        return loadGamePort.loadById(query.id());
    }
}
