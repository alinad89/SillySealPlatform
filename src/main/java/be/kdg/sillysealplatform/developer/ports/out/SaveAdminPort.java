package be.kdg.sillysealplatform.developer.ports.out;

import be.kdg.sillysealplatform.developer.domain.Administrator;

public interface SaveAdminPort {
    Administrator save(Administrator administrator);
}
