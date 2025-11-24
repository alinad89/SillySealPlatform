package be.kdg.sillysealplatform.developer.domain.ports.in;

import be.kdg.sillysealplatform.developer.domain.Developer;
import be.kdg.sillysealplatform.developer.domain.ports.in.query.GetDeveloperByEmail;

public interface GetDeveloperByEmailQuery {
    Developer getDeveloperByEmail(GetDeveloperByEmail query);
}
