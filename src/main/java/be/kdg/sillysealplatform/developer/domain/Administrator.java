package be.kdg.sillysealplatform.developer.domain;

import be.kdg.sillysealplatform.common.events.DomainEvent;
import be.kdg.sillysealplatform.common.events.GameBackendBundleUploadedEvent;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
public class Administrator {

    private AdministratorId id;
    private String email;
    private String sub;
    private List<DomainEvent> events = new ArrayList<>();


    private Administrator(String email,String sub) {
        this.email = email;
        this.sub = sub;
    }

    public static Administrator create(AdministratorId id, String email, String sub) {
        Administrator admin = new Administrator(email, sub);
        admin.id = (id != null)
                ? id
                : new AdministratorId(UUID.randomUUID());
        return admin;
    }
    public static Administrator rehydrate(AdministratorId id,String email,String sub) {
        Administrator admin = new Administrator(email,sub);
        admin.id = id;
        return admin;
    }

    public Game markGameOnline(Game game) {
        if (this.id == null) {
            throw new IllegalStateException("Admin must have an id before approving games.");
        }

        game.markOnline();

        if (game.getBackendBundleUrl() != null && !game.getBackendBundleUrl().isBlank()) {
            registerEvent(new GameBackendBundleUploadedEvent(
                    game.getId().id(),
                    game.getBackendBundleUrl()
            ));
        }

        return game;
    }

    private void registerEvent(DomainEvent event) {
        this.events.add(event);
    }
    public List<DomainEvent> pullEvents() {
        List<DomainEvent> copy = List.copyOf(this.events);
        this.events.clear();
        return copy;
    }


}
