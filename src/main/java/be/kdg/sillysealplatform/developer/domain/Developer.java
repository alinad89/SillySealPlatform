package be.kdg.sillysealplatform.developer.domain;

import lombok.Getter;


import java.util.UUID;

@Getter
public class Developer {

    private DeveloperId id;
    private String name;
    private String email;
    private DeveloperApiKey currentApiKey;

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
        developer.currentApiKey = DeveloperApiKey.generate();
        return developer;
    }


    public static Developer rehydrate(DeveloperId id, String name, String email, DeveloperApiKey currentApiKey) {
        Developer developer = new Developer(name, email);
        developer.id = id;
        developer.currentApiKey = currentApiKey;
        return developer;
    }


    public void regenerateApiKey() {
        currentApiKey = DeveloperApiKey.generate();
    }
}
