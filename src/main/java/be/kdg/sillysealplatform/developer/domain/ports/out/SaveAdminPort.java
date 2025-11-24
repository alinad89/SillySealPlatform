package be.kdg.sillysealplatform.developer.domain.ports.out;

import be.kdg.sillysealplatform.developer.domain.Administrator;

public interface SaveAdminPort {
    Administrator save(Administrator administrator);
}
