package be.kdg.sillysealplatform.developer.domain.ports.in;

import be.kdg.sillysealplatform.developer.domain.Developer;
import be.kdg.sillysealplatform.developer.domain.ports.in.query.GetDeveloperById;

public interface GetDeveloperByIdQuery {
    Developer getDeveloperById(GetDeveloperById query);
}
