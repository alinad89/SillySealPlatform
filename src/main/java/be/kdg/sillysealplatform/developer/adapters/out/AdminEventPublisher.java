package be.kdg.sillysealplatform.developer.adapters.out;

import be.kdg.sillysealplatform.developer.domain.Administrator;
import be.kdg.sillysealplatform.developer.domain.ports.out.SaveAdminPort;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class AdminEventPublisher implements SaveAdminPort {
    private final ApplicationEventPublisher applicationEventPublisher;

    public AdminEventPublisher(ApplicationEventPublisher applicationEventPublisher) {
        this.applicationEventPublisher = applicationEventPublisher;
    }

    @Override
    public Administrator save(Administrator administrator) {
        administrator.getEvents().forEach(applicationEventPublisher::publishEvent);
        return administrator;

    }
}
