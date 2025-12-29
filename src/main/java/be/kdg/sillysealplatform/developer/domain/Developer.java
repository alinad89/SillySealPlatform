package be.kdg.sillysealplatform.developer.domain;

import be.kdg.sillysealplatform.developer.domain.value.DeveloperApiKey;
import be.kdg.sillysealplatform.developer.domain.value.id.DeveloperId;
import be.kdg.sillysealplatform.developer.domain.value.id.ExternalUserReference;
import lombok.Getter;

@Getter
public class Developer {

    private DeveloperId id;
    private String name;
    private String email;
    private DeveloperApiKey currentApiKey;
    private ExternalUserReference reference;

    private Developer(String name, String email, ExternalUserReference reference) {
        this.name = name;
        this.email = email;
        this.reference = reference;
    }

    private Developer(DeveloperId id, String name, String email, ExternalUserReference reference) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.reference = reference;
    }
    public static Developer create(ExternalUserReference reference, String name, String email) {
        Developer developer = new Developer(DeveloperId.generate(), name, email, reference);
        developer.currentApiKey = DeveloperApiKey.generate();
        return developer;
    }

    public static Developer rehydrate(DeveloperId id, String name, String email, DeveloperApiKey currentApiKey, ExternalUserReference reference) {
        Developer developer = new Developer(id, name, email, reference);
        developer.currentApiKey = currentApiKey;
        return developer;
    }

    public String getSub() {
        return reference.sub();
    }


    public void regenerateApiKey() {
        currentApiKey = DeveloperApiKey.generate();
    }
}
