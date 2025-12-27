package be.kdg.sillysealplatform.developer.port.out;

import be.kdg.sillysealplatform.developer.domain.Developer;

public interface SaveDeveloperPort {
    Developer save(Developer developer);
}
