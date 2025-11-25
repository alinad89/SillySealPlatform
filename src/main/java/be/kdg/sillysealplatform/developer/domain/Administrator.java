package be.kdg.sillysealplatform.developer.domain;


import lombok.Getter;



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



}
