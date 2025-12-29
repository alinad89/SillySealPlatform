package be.kdg.sillysealplatform.developer.domain;


import be.kdg.sillysealplatform.developer.domain.value.id.AdministratorId;
import be.kdg.sillysealplatform.developer.domain.value.id.ExternalUserReference;
import lombok.Getter;


@Getter

public class Administrator {

    private AdministratorId id;
    private String email;
    private ExternalUserReference reference;


    private Administrator(String email,ExternalUserReference reference) {
        this.email = email;
        this.reference = reference;
    }

    public static Administrator create(AdministratorId id, String email, ExternalUserReference reference) {
        Administrator admin = new Administrator(email, reference);
        admin.id = (id != null)
                ? id
                : AdministratorId.generate();
        return admin;
    }

    public static Administrator rehydrate(AdministratorId id, String email, ExternalUserReference reference) {
        Administrator admin = new Administrator(email, reference);
        admin.id = id;
        return admin;
    }

    public String getSub() {
        return reference.sub();
    }



}
