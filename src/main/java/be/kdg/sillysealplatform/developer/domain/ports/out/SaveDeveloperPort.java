package be.kdg.sillysealplatform.developer.domain.ports.out;

import be.kdg.sillysealplatform.developer.domain.Developer;

public interface SaveDeveloperPort {
    Developer save(Developer developer);
}
