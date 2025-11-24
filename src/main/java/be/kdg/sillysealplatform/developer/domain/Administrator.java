package be.kdg.sillysealplatform.developer.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@Getter
public class Administrator {

    private AdministratorId id;
    private String email;
    private String sub;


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
        return game;
    }

}
