package be.kdg.sillysealplatform.developer.domain;

import lombok.Getter;


import java.util.UUID;

@Getter
public class Developer {

    private DeveloperId id;
    private String name;
    private String email;

    private Developer(String name, String email) {
        this.name = name;
        this.email = email;
    }
    // TODO: refactor and add external reference
    public static Developer create(DeveloperId id, String name, String email) {
        Developer developer = new Developer(name, email);
        developer.id = (id != null)
                ? id
                : new DeveloperId(UUID.randomUUID());
        return developer;
    }


    public static Developer rehydrate(DeveloperId id, String name, String email) {
        Developer developer = new Developer(name, email);
        developer.id = id;
        return developer;
    }


}
